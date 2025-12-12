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
import lombok.RequiredArgsConstructor;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CallServiceImpl implements CallService {

    private final CallRepository callRepository;
    private final UserRepository userRepository;


    private static final BigDecimal RATE_PER_SECOND = new BigDecimal("0.05");

    @Override
    @Transactional
    public Call createCall(CallRequestDTO request) {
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
                .userHasRated(false)
                .translatorHasRated(false)
                .isEndCall(false)
                .sum(BigDecimal.ZERO)
                .build();

        call.setCreatedAt(LocalDateTime.now());

        return callRepository.save(call);
    }

    @Override
    @Transactional
    public Call updateCallStatus(Long callId, CallStatusUpdateDTO updateDTO) {
        Call call = callRepository.findById(callId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Call not found"));

        CallStatus currentStatus = call.getCallStatus();
        CallStatus newStatus = updateDTO.getStatus();


        if (!isTransitionValid(currentStatus, newStatus)) {
            throw new InvalidCallTransitionException(
                    "Invalid call status transition: Cannot move from " + currentStatus + " to " + newStatus
            );
        }

        if (currentStatus.isTerminal()) { //
            throw new InvalidCallTransitionException(
                    "Call is already in a final state (" + currentStatus + ") and cannot be updated"
            );
        }

        if (newStatus == CallStatus.ACTIVE && call.getStartTime() == null) {
            call.setStartTime(LocalDateTime.now());
        }

        if (newStatus.isTerminal()) {
            call.setIsEndCall(true);

            if (call.getEndTime() == null) {
                call.setEndTime(LocalDateTime.now());
            }

            if (newStatus == CallStatus.ENDED) {
                if (call.getStartTime() == null) {
                    throw new InvalidCallTransitionException(
                            "Cannot transition to ENDED: Call was never ACTIVE (startTime is null)."
                    );
                }

                long seconds = Duration.between(call.getStartTime(), call.getEndTime()).getSeconds();
                call.setDuration((int) seconds);

                BigDecimal durationSeconds = BigDecimal.valueOf(seconds);
                BigDecimal totalCost = RATE_PER_SECOND.multiply(durationSeconds);

                call.setSum(totalCost);
                chargeAndTransferFunds(call, totalCost);

            } else {
                call.setDuration(0);
                call.setSum(BigDecimal.ZERO);
            }
        }

        call.setCallStatus(newStatus);
        call.setUpdatedAt(LocalDateTime.now());

        return callRepository.save(call);
    }

    private void chargeAndTransferFunds(Call call, BigDecimal cost) {
        Long callerId = call.getCaller().getId();
        Long recipientId = call.getRecipient().getId();

        Long id1 = Math.min(callerId, recipientId);
        Long id2 = Math.max(callerId, recipientId);

        User user1 = userRepository.findByIdWithLock(id1)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User not found for locking (ID: " + id1 + ")."));
        User user2 = userRepository.findByIdWithLock(id2)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User not found for locking (ID: " + id2 + ")."));

        final User caller;
        final User recipient;

        if (user1.getId().equals(callerId)) {
            caller = user1;
            recipient = user2;
        } else {
            caller = user2;
            recipient = user1;
        }

        BigDecimal callerCurrentBalance = caller.getBalance();
        if (callerCurrentBalance.compareTo(cost) < 0) {
            throw new InsufficientBalanceException(
                    "Caller ID " + caller.getId() + " insufficient funds to pay for call " + call.getId()
            );
        }

        BigDecimal callerNewBalance = callerCurrentBalance.subtract(cost);
        caller.setBalance(callerNewBalance);

        BigDecimal recipientCurrentBalance = recipient.getBalance();
        BigDecimal recipientNewBalance = recipientCurrentBalance.add(cost);
        recipient.setBalance(recipientNewBalance);

        userRepository.save(caller);
        userRepository.save(recipient);
    }



    @Override
    public Call findOne(Long id) {
        return callRepository.findById(id)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Call not found"));
    }

    @Override
    public void delete(Long callId) {
        callRepository.deleteById(callId);
    }

    private boolean isTransitionValid(CallStatus currentStatus, CallStatus newStatus) {
        if (currentStatus == newStatus) {
            return true;
        }

        switch (currentStatus) {
            case CREATED:
                return newStatus == CallStatus.RINGING || newStatus == CallStatus.ACTIVE
                        || newStatus == CallStatus.CANCELLED || newStatus == CallStatus.TIMEOUT
                        || newStatus == CallStatus.REJECTED;

            case RINGING:
                return newStatus == CallStatus.ACTIVE
                        || newStatus == CallStatus.CANCELLED || newStatus == CallStatus.TIMEOUT
                        || newStatus == CallStatus.REJECTED;

            case ACTIVE:
                return newStatus == CallStatus.ENDED;

            case ENDED:
            case CANCELLED:
            case TIMEOUT:
            case REJECTED:
                return false;

            default:
                return false;
        }
    }
}
