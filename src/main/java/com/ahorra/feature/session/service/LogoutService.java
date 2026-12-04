package com.ahorra.feature.session.service;
import com.ahorra.client.dto.response.LogoutResponse;

/** Signs a user out. */
public interface LogoutService {
    LogoutResponse logout(String sessionId);
}
