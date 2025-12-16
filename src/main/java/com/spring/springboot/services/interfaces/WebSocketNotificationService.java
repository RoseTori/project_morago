package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.responses.WsNotificationDTO;
import com.spring.springboot.models.Call;
import com.spring.springboot.models.Notification;

public interface WebSocketNotificationService {

    void notifyCallStatusChange(Call call);

    void notifyTransactionStatusChange(Object transaction);

    void notifyAdminAction(Notification notification);

    // NEW: send structured notification to a specific user
    void notifyUser(Long userId, WsNotificationDTO payload);

    // Optional convenience overload
    void notifyUser(Long userId, String type, String title, String message);
}