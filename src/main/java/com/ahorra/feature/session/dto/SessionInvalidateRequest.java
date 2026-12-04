package com.ahorra.feature.session.dto;

import com.ahorra.feature.session.web.AdminSessionController;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Body of POST /admin/sessions/invalidate-by-username, sent by internal-auth-server. */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SessionInvalidateRequest {

    private String username;
}
