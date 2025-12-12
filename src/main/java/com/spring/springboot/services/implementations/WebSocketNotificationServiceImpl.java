package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.responses.CallEventDTO;
import com.spring.springboot.models.Call;
import com.spring.springboot.models.Deposit;
import com.spring.springboot.models.Notification;
import com.spring.springboot.models.Withdrawal;
import com.spring.springboot.services.interfaces.WebSocketNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WebSocketNotificationServiceImpl implements WebSocketNotificationService {

    private final SimpMessagingTemplate messagingTemplate;

    private static final String CALL_DESTINATION = "/queue/calls";
    private static final String TRANSACTION_DESTINATION = "/queue/transactions";
    private static final String GENERAL_NOTIFICATION_DESTINATION = "/queue/notifications";
    private static final String ADMIN_DESTINATION = "/topic/admin/notifications";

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

    public void notifyTransactionStatusChange(Object transaction) {
        Long userId;
        String eventType;
        String status;

        if (transaction instanceof Deposit deposit) {
            userId = deposit.getUser().getId();
            status = deposit.getStatus();
            eventType = "DEPOSIT_STATUS_UPDATE";
        } else if (transaction instanceof Withdrawal withdrawal) {
            userId = withdrawal.getUser().getId();
            status = withdrawal.getStatus();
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
