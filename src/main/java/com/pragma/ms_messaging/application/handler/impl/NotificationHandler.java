package com.pragma.ms_messaging.application.handler.impl;

import com.pragma.ms_messaging.application.dto.NotificationRequest;
import com.pragma.ms_messaging.application.dto.NotificationResponse;
import com.pragma.ms_messaging.application.handler.INotificationHandler;
import com.pragma.ms_messaging.domain.api.INotificationServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationHandler implements INotificationHandler {
    private final INotificationServicePort notificationServicePort;

    @Override
    public NotificationResponse sendNotification(NotificationRequest notificationRequest) {
        Boolean result = notificationServicePort.sendNotification(notificationRequest.getPhone(), notificationRequest.getMessage());

        if(Boolean.TRUE.equals(result)) {
            return NotificationResponse.builder().message("Notification sent successfully").status("OK").build();
        }
        return NotificationResponse.builder().message("Notification not sent").status("ERROR").build();
    }
}
