package com.pragma.ms_messaging.domain.usecase;

import com.pragma.ms_messaging.domain.api.INotificationServicePort;
import com.pragma.ms_messaging.domain.spi.INotificationSenderPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@RequiredArgsConstructor
@Slf4j
public class NotificationUseCase implements INotificationServicePort {

    private final INotificationSenderPort notificationSenderPort;

    @Override
    public Boolean sendNotification(String phone, String text) {
        log.info("Sending message....");
        notificationSenderPort.sendNotification(phone, text);
        return Boolean.TRUE;
    }
}
