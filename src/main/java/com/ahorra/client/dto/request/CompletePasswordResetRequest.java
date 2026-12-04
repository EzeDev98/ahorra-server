package com.ahorra.client.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Reset token and new password sent to internal-auth-server to finish a password reset. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompletePasswordResetRequest {
    private String resetToken;
    private String newPassword;
    private String confirmPassword;
}