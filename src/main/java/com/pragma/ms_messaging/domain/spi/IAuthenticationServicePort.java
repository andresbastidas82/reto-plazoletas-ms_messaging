package com.pragma.ms_messaging.domain.spi;

public interface IAuthenticationServicePort {
    Long getUserIdOfToken();
    String getNameOfToken();
    String getEmailOfToken();
    Long getRestaurantIdOfToken();
}
