package com.kozel.auth.service.exception;

public class ImmutableFieldException extends RuntimeException {
    public ImmutableFieldException(String message) {
        super(message);
    }

    public ImmutableFieldException(String message, Throwable cause) {
        super(message, cause);
    }
}
