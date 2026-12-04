package com.ahorra.common.exception;

/** Thrown for an unexpected server-side failure. Maps to HTTP 500. */
public class InternalServerErrorException extends RuntimeException {
    public InternalServerErrorException(String message, Throwable cause) {
        super(message, cause);
    }
}
