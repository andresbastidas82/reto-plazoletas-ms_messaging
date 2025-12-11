package com.pragma.ms_messaging.infrastructure.exception;

public class ErrorTwilioException extends RuntimeException {
    public ErrorTwilioException(String message) {
        super(message);
    }
}
