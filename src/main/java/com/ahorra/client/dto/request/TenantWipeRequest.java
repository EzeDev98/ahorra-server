package com.ahorra.client.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** App id and confirmation phrase sent to internal-auth-server to wipe Ahorra's records there. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TenantWipeRequest {
    private String appId;
    private String confirmation;
}
