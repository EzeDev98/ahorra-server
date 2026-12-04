package com.ahorra.feature.admin.service;

import com.ahorra.client.dto.response.InternalAuthApiResponse;
import com.ahorra.client.dto.response.TenantWipeResponse;
import com.ahorra.client.service.InternalAuthClient;
import com.ahorra.feature.session.repository.UserSessionRepository;
import com.ahorra.feature.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.Map;

/** Deletes all Ahorra data, then asks internal-auth-server to delete Ahorra's records there. */
@Slf4j
@Service
@RequiredArgsConstructor
public class DatabaseResetService {

    private final UserSessionRepository userSessionRepository;
    private final UserRepository userRepository;

    private final InternalAuthClient authClient;

    public record ResetResult(Map<String, Long> deletedCounts) {
    }

    @Transactional
    public ResetResult wipeDatabase() {
        Map<String, Long> counts = new LinkedHashMap<>();
        counts.put("userSessions", userSessionRepository.count());
        counts.put("users", userRepository.count());

        log.warn("[Reset] Wiping database. ");

        userSessionRepository.deleteAllInBatch();
        userRepository.deleteAllInBatch();

        log.warn("[Reset] SyncPoint database rows cleared.");

        return new ResetResult(counts);
    }

    public Map<String, Long> wipeInternalAuthTenantData() {
        InternalAuthApiResponse<TenantWipeResponse> response = authClient.wipeTenantData();
        TenantWipeResponse body = response.getData();
        Map<String, Long> counts = body != null ? body.getDeletedCounts() : Map.of();
        log.warn("[Reset] internal-auth-server tenant data wiped. counts={}", counts);
        return counts;
    }
}
