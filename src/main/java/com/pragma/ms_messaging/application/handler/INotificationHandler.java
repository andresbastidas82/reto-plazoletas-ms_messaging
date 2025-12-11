package com.pragma.ms_messaging.application.handler;

import com.pragma.ms_messaging.application.dto.NotificationRequest;
import com.pragma.ms_messaging.application.dto.NotificationResponse;

public interface INotificationHandler {

    NotificationResponse sendNotification(NotificationRequest notificationRequest);
}
