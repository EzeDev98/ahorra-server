package com.ahorra.common.exception;

/** Thrown when a registration is invalid or cannot be completed. */
public class RegistrationException extends RuntimeException {

    public RegistrationException(String message) {
        super(message);
    }
}