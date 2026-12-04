package com.ahorra.feature.passwordreset.constants;

import lombok.Getter;
import lombok.Setter;

/** How long a password reset token stays valid. */
@Getter
@Setter
public class PasswordToken {
    private int expirationMinutes = 10;
}