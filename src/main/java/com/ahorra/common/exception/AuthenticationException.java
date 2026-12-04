package com.ahorra.common.exception;

/** Thrown when sign-in fails. */
public class AuthenticationException extends RuntimeException{
    public AuthenticationException(String message) {
        super(message);
    }
}
