package com.ahorra.feature.session.service;
import com.ahorra.feature.session.dto.InvalidatedSessionResponse;

/** Creates, refreshes, checks and closes user sessions. */
public interface SessionManagementService {
    void createSession(Long userId, String phoneNumber, String token);
    void invalidateSession(String token);
    InvalidatedSessionResponse invalidateUserSessionByAdmin(String phoneNumber);
    void updateSessionOnRefresh(String phoneNumber, String newToken);
    boolean hasActiveSession(String phoneNumber);
}
