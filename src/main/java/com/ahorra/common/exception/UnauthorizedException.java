package com.ahorra.common.exception;

import lombok.Getter;

/** Thrown when the caller is not allowed to perform an action. */
@Getter
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
