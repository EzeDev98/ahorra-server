package com.ahorra.common.exception;

/** Thrown when internal-auth-server rejects a registration. */
public class InternalAuthRegistrationFailedException extends RuntimeException {

    public InternalAuthRegistrationFailedException(String message) {
        super(message);
    }
}
