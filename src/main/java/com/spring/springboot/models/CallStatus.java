package com.spring.springboot.models;

public enum CallStatus {
    CREATED,
    RINGING,
    ACTIVE,
    ENDED,
    CANCELLED,
    TIMEOUT,
    REJECTED;

    public boolean isTerminal() {
        return this == ENDED || this == CANCELLED || this == TIMEOUT || this == REJECTED;
    }

    public boolean isAttempting() {
        return this == CREATED || this == RINGING;
    }
}
