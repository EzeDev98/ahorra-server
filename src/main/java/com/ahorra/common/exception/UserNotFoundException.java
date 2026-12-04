package com.ahorra.common.exception;

/** Thrown when no user matches the given identifier. */
public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String message) {
        super(message);
    }
}
