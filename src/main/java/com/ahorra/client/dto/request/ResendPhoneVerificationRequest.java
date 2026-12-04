package com.ahorra.client.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Phone number sent to internal-auth-server to resend the verification OTP. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResendPhoneVerificationRequest {
    private String phoneNumber;
}
