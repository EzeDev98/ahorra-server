package com.ahorra.common.exception;

/** Thrown when an OTP has been tried too many times. */
public class MaxAttemptsExceededException extends RuntimeException {
    public MaxAttemptsExceededException(String message) {
        super(message);
    }
}
