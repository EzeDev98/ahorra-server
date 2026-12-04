package com.ahorra.client.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;

/** Whether internal-auth-server still holds a live session for a user. */
@Data
@NoArgsConstructor
public class SessionStatusResponse {
    private boolean active;
}
