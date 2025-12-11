package com.pragma.ms_messaging.infrastructure.out.twilio;

import com.pragma.ms_messaging.domain.spi.INotificationSenderPort;
import com.pragma.ms_messaging.infrastructure.configuration.TwilioConfiguration;
import com.pragma.ms_messaging.infrastructure.exception.ErrorTwilioException;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class TwilioNotificationSenderAdapter implements INotificationSenderPort {

    private final TwilioConfiguration twilioConfiguration;

    @PostConstruct
    public void initTwilio() {
        Twilio.init(twilioConfiguration.getAccountSid(), twilioConfiguration.getAuthToken());
        log.info("Twilio initialized with account SID: {}", twilioConfiguration.getAccountSid());
    }

    @Override
    public void sendNotification(String to, String message) {
        try{
            PhoneNumber toPhoneNumber = new PhoneNumber(to);
            PhoneNumber fromPhoneNumber = new PhoneNumber(twilioConfiguration.getPhoneNumber());
            Message.creator(toPhoneNumber, fromPhoneNumber, message).create();

            log.info("SMS sent to {}", to);
        } catch (Exception e) {
            log.error("Error sending SMS: {}", e.getMessage());
            throw new ErrorTwilioException("Error sending SMS : " + e.getMessage());
        }
    }
}
