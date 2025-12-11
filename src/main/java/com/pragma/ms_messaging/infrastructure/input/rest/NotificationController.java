package com.pragma.ms_messaging.infrastructure.input.rest;

import com.pragma.ms_messaging.application.dto.NotificationRequest;
import com.pragma.ms_messaging.application.dto.NotificationResponse;
import com.pragma.ms_messaging.application.handler.INotificationHandler;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/messaging")
@RequiredArgsConstructor
public class NotificationController {

    private final INotificationHandler notificationHandler;

    @PostMapping("/send-notification")
    public ResponseEntity<NotificationResponse> sendNotification(@Valid @RequestBody NotificationRequest notificationRequest) {
        return ResponseEntity.ok(notificationHandler.sendNotification(notificationRequest));
    }
}
