package com.pragma.ms_messaging.infrastructure.security.adapter;

import com.pragma.ms_messaging.domain.spi.IAuthenticationServicePort;
import com.pragma.ms_messaging.infrastructure.security.PrincipalProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthAdapter implements IAuthenticationServicePort {

    private final PrincipalProvider principalProvider;

    @Override
    public Long getUserIdOfToken() {
        return principalProvider.getUserId();
    }

    @Override
    public String getNameOfToken() {
        return principalProvider.getUserName();
    }

    @Override
    public String getEmailOfToken() {
        return principalProvider.getUserEmail();
    }

    @Override
    public Long getRestaurantIdOfToken() {
        return principalProvider.getRestaurantId();
    }
}
