package com.ahorra.client.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Map;

/** Per-table delete counts internal-auth-server returns after a wipe. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TenantWipeResponse {
    private String appId;
    private Map<String, Long> deletedCounts;
}
