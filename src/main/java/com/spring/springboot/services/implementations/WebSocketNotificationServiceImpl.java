package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.responses.CallEventDTO;
import com.spring.springboot.dto.responses.WsNotificationDTO;
import com.spring.springboot.models.Call;
import com.spring.springboot.models.Deposit;
import com.spring.springboot.models.Notification;
import com.spring.springboot.models.Withdrawal;
import com.spring.springboot.services.interfaces.WebSocketNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class WebSocketNotificationServiceImpl implements WebSocketNotificationService {

    private final SimpMessagingTemplate messagingTemplate;

    private static final String CALL_DESTINATION = "/queue/calls";
    private static final String TRANSACTION_DESTINATION = "/queue/transactions";
    private static final String GENERAL_NOTIFICATION_DESTINATION = "/queue/notifications";
    private static final String ADMIN_DESTINATION = "/topic/admin/notifications";

    @Override
    public void notifyCallStatusChange(Call call) {
        Long recipientId = call.getRecipient().getId();
        Long callerId = call.getCaller().getId();

        messagingTemplate.convertAndSendToUser(
                recipientId.toString(),
                CALL_DESTINATION,
                createCallEvent(call, "RECIPIENT_CALL_UPDATE")
        );

        messagingTemplate.convertAndSendToUser(
                callerId.toString(),
                CALL_DESTINATION,
                createCallEvent(call, "CALLER_CALL_UPDATE")
        );
    }

    @Override
    public void notifyTransactionStatusChange(Object transaction) {
        Long userId;
        String eventType;
        String status;

        if (transaction instanceof Deposit deposit) {
            userId = deposit.getUser().getId();
            // Deposit status in your project looks like String (based on your old code)
            status = deposit.getStatus();
            eventType = "DEPOSIT_STATUS_UPDATE";
        } else if (transaction instanceof Withdrawal withdrawal) {
            userId = withdrawal.getUser().getId();
            // Withdrawal status is enum -> convert to String safely
            status = withdrawal.getStatus() != null ? withdrawal.getStatus().name() : "UNKNOWN";
            eventType = "WITHDRAWAL_STATUS_UPDATE";
        } else {
            return;
        }

        String message = String.format("%s: Status changed to %s.", eventType, status);

        messagingTemplate.convertAndSendToUser(
                userId.toString(),
                TRANSACTION_DESTINATION,
                message
        );
    }

    @Override
    public void notifyAdminAction(Notification notification) {
        if (notification.getUser() != null) {
            Long userId = notification.getUser().getId();
            messagingTemplate.convertAndSendToUser(
                    userId.toString(),
                    GENERAL_NOTIFICATION_DESTINATION,
                    notification.getText()
            );
        } else {
            messagingTemplate.convertAndSend(ADMIN_DESTINATION, notification.getText());
        }
    }

    // =========================
    // NEW METHODS FOR ADMIN TASK
    // =========================

    @Override
    public void notifyUser(Long userId, WsNotificationDTO payload) {
        if (userId == null || payload == null) return;

        // Ensure timestamp is always present
        if (payload.getTimestamp() == null) {
            payload.setTimestamp(LocalDateTime.now());
        }

        messagingTemplate.convertAndSendToUser(
                userId.toString(),
                GENERAL_NOTIFICATION_DESTINATION,
                payload
        );
    }

    @Override
    public void notifyUser(Long userId, String type, String title, String message) {
        WsNotificationDTO payload = WsNotificationDTO.builder()
                .type(type)
                .title(title)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();

        notifyUser(userId, payload);
    }

    private Object createCallEvent(Call call, String role) {
        return new CallEventDTO(
                role,
                call.getId(),
                call.getCallStatus().name(),
                call.getChannelName(),
                call.getDuration()
        );
    }
}