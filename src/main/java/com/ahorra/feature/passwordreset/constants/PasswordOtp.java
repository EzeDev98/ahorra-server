package com.ahorra.feature.passwordreset.constants;

import lombok.Getter;
import lombok.Setter;

/** Password reset OTP settings: length, expiry, maximum attempts and resend cooldown. */
@Getter
@Setter
public class PasswordOtp {
    private int length = 6;
    private int expirationMinutes = 5;
    private int maxAttempts = 5;
    private int resendCooldownSeconds = 60;
}