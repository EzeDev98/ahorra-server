package com.ahorra.feature.auth.service;
import com.ahorra.client.dto.response.LoginResponse;

/** Signs users in and refreshes their access tokens. */
public interface AuthService {
    LoginResponse login(String username, String password);
    LoginResponse refreshAccessToken(String refreshToken);
}
