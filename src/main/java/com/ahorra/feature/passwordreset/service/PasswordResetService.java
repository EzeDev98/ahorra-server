package com.ahorra.feature.passwordreset.service;

import com.ahorra.client.dto.request.CompletePasswordResetRequest;
import com.ahorra.client.dto.request.PasswordResetRequest;
import com.ahorra.client.dto.request.VerifyOtpRequest;
import com.ahorra.client.dto.response.PasswordResetResponse;
import com.ahorra.client.dto.response.VerifyOtpResponse;

/** Requests a reset OTP, verifies it and sets the new password. */
public interface PasswordResetService {

    PasswordResetResponse requestOtp(PasswordResetRequest request);

    VerifyOtpResponse verifyOtp(VerifyOtpRequest request);

    PasswordResetResponse completeReset(CompletePasswordResetRequest request);
}