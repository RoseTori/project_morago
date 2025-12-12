package com.spring.springboot.services.interfaces;

import com.spring.springboot.models.Call;
import com.spring.springboot.models.Notification;

public interface WebSocketNotificationService {

    void notifyCallStatusChange(Call call);

    void notifyTransactionStatusChange(Object transaction);

    void notifyAdminAction(Notification notification);
}
