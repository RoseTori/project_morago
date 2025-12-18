package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.requests.CallRequestDTO;
import com.spring.springboot.dto.updates.CallStatusUpdateDTO;
import com.spring.springboot.exceptions.InsufficientBalanceException;
import com.spring.springboot.exceptions.InvalidCallTransitionException;
import com.spring.springboot.models.Call;
import com.spring.springboot.models.CallStatus;
import com.spring.springboot.models.User;
import com.spring.springboot.repositories.CallRepository;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.services.interfaces.CallService;
import com.spring.springboot.services.interfaces.NotificationService;
import com.spring.springboot.services.interfaces.WebSocketNotificationService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CallServiceImpl implements CallService {

    private static final Logger log = LoggerFactory.getLogger(CallServiceImpl.class);

    private final CallRepository callRepository;
    private final UserRepository userRepository;

    private static final BigDecimal RATE_PER_SECOND = new BigDecimal("0.05");
    private final WebSocketNotificationService notificationService;



    @Override
    @Transactional
    public Call createCall(CallRequestDTO request) {

        Long currentUserId = getCurrentUserId();

        if (!request.getCallerId().equals(currentUserId)) {
            log.warn(
                    "CALL_CREATE_DENIED userId={} requestedCallerId={}",
                    currentUserId, request.getCallerId()
            );
            throw new AccessDeniedException("Cannot create a call on behalf of another user.");
        }

        User caller = userRepository.findById(request.getCallerId())
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Caller not found"));

        User recipient = userRepository.findById(request.getRecipientId())
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Recipient not found"));

        Call call = Call.builder()
                .caller(caller)
                .recipient(recipient)
                .channelName(request.getChannelName())
                .callStatus(CallStatus.CREATED)
                .duration(0)
                .sum(BigDecimal.ZERO)
                .build();

        call.setCreatedAt(LocalDateTime.now());

        Call saved = callRepository.save(call);

        log.info(
                "CALL_CREATED callId={} callerId={} recipientId={}",
                saved.getId(),
                caller.getId(),
                recipient.getId()
        );

        return saved;
    }

    @Override
    @Transactional
    public Call updateCallStatus(Long callId, CallStatusUpdateDTO updateDTO) {

        Call call = callRepository.findById(callId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Call not found"));

        checkCallParticipant(call);


        CallStatus current = call.getCallStatus();
        CallStatus next = updateDTO.getStatus();

        log.info(
                "CALL_STATUS_TRANSITION_ATTEMPT callId={} from={} to={}",
                callId, current, next
        );

        if (!isTransitionValid(current, next)) {
            log.warn(
                    "CALL_STATUS_TRANSITION_INVALID callId={} from={} to={}",
                    callId, current, next
            );
            throw new InvalidCallTransitionException("Invalid call status transition");
        }

        if (next == CallStatus.ACTIVE && call.getStartTime() == null) {
            call.setStartTime(LocalDateTime.now());
            log.info("CALL_STARTED callId={}", callId);
        }

        if (next.isTerminal()) {
            call.setEndTime(LocalDateTime.now());

            if (next == CallStatus.ENDED) {
                long seconds = Duration.between(call.getStartTime(), call.getEndTime()).getSeconds();
                call.setDuration((int) seconds);

                BigDecimal cost = RATE_PER_SECOND.multiply(BigDecimal.valueOf(seconds));
                call.setSum(cost);

                chargeAndTransferFunds(call, cost);

                log.info(
                        "CALL_ENDED callId={} durationSeconds={} cost={}",
                        callId, seconds, cost
                );
            }
        }

        call.setCallStatus(next);
        call.setUpdatedAt(LocalDateTime.now());

        Call savedCall = callRepository.save(call);

        notificationService.notifyCallStatusChange(savedCall);

        return callRepository.save(call);
    }

    private void chargeAndTransferFunds(Call call, BigDecimal cost) {

        User caller = userRepository.findByIdWithLock(call.getCaller().getId())
                .orElseThrow();

        User recipient = userRepository.findByIdWithLock(call.getRecipient().getId())
                .orElseThrow();

        if (caller.getBalance().compareTo(cost) < 0) {
            log.warn(
                    "CALL_BILLING_FAILED_INSUFFICIENT_FUNDS callId={} callerId={} balance={} cost={}",
                    call.getId(),
                    caller.getId(),
                    caller.getBalance(),
                    cost
            );
            throw new InsufficientBalanceException("Insufficient funds");
        }

        caller.setBalance(caller.getBalance().subtract(cost));
        recipient.setBalance(recipient.getBalance().add(cost));

        userRepository.save(caller);
        userRepository.save(recipient);

        log.info(
                "MONEY_TRANSFER callId={} fromUser={} toUser={} amount={}",
                call.getId(),
                caller.getId(),
                recipient.getId(),
                cost
        );
    }

    @Override
    public Call findOne(Long id) {
        Call call = callRepository.findById(id)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Call not found"));
        checkCallParticipant(call);
        return call;
    }

    @Override
    public void delete(Long callId) {
        Call call = callRepository.findById(callId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Call not found"));

        checkCallParticipant(call);

        callRepository.deleteById(callId);
        log.info("CALL_DELETED callId={}", callId);
    }

    private boolean isTransitionValid(CallStatus current, CallStatus next) {
        return switch (current) {
            case CREATED -> next == CallStatus.RINGING || next == CallStatus.ACTIVE
                    || next == CallStatus.CANCELLED || next == CallStatus.TIMEOUT
                    || next == CallStatus.REJECTED;
            case RINGING -> next == CallStatus.ACTIVE
                    || next == CallStatus.CANCELLED
                    || next == CallStatus.TIMEOUT
                    || next == CallStatus.REJECTED;
            case ACTIVE -> next == CallStatus.ENDED;
            default -> false;
        };
    }

    private Long getCurrentUserId() {
        Object currentId = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (currentId instanceof Long id) {
            return id;
        }

        throw new AccessDeniedException("User is not authenticated or ID could not be retrieved.");
    }

    private void checkCallParticipant(Call call) {
        Long currentUserId = getCurrentUserId();

        boolean isParticipant = call.getCaller().getId().equals(currentUserId) ||
                call.getRecipient().getId().equals(currentUserId);

        if (!isParticipant) {
            log.warn(
                    "CALL_ACCESS_DENIED callId={} userId={}",
                    call.getId(), currentUserId
            );
            throw new AccessDeniedException("Access denied. User is not a participant.");
        }
    }
}
