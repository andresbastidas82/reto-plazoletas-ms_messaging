package com.pragma.ms_messaging.domain.api;

public interface INotificationServicePort {

    Boolean sendNotification(String phone, String text);
}
