package com.ahorra.common.exception;

import org.springframework.http.HttpStatus;

/** Thrown when internal-auth-server returns an error. Carries the status and message it sent. */
public class InternalAuthCallException extends RuntimeException {

    private final HttpStatus status;

    public InternalAuthCallException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
