package com.ahorra.common.exception;

/** Thrown when a registration uses details that belong to an existing user. */
public class UserAlreadyExistsException extends RuntimeException{
    public UserAlreadyExistsException(String message) {
        super(message);
    }
}
