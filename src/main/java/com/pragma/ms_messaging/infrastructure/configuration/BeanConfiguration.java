package com.pragma.ms_messaging.infrastructure.configuration;

import com.pragma.ms_messaging.domain.api.INotificationServicePort;
import com.pragma.ms_messaging.domain.spi.INotificationSenderPort;
import com.pragma.ms_messaging.domain.usecase.NotificationUseCase;
import com.pragma.ms_messaging.infrastructure.out.twilio.TwilioNotificationSenderAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final TwilioConfiguration twilioConfiguration;

    @Bean
    public INotificationSenderPort smsSenderPort() {
        return new TwilioNotificationSenderAdapter(twilioConfiguration);
    }

    @Bean
    public INotificationServicePort smsServicePort() {
        return new NotificationUseCase(smsSenderPort());
    }
}
