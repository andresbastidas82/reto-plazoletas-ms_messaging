package com.pragma.ms_messaging.domain.spi;

public interface INotificationSenderPort {
    void sendNotification(String to, String message);
}
