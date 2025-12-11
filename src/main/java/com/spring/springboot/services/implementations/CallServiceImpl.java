package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.requests.CallRequestDTO;
import com.spring.springboot.dto.updates.CallStatusUpdateDTO;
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

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CallServiceImpl implements CallService {

    private final CallRepository callRepository;
    private final UserRepository userRepository;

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

        if (currentStatus.isTerminal()) {
            throw new InvalidCallTransitionException(
                    "Call is alreadu in a finla state (" + currentStatus + ") and cannot be updated"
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
            } else {
                call.setDuration(0);
            }
        }

        call.setCallStatus(newStatus);
        call.setUpdatedAt(LocalDateTime.now());

        return callRepository.save(call);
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
