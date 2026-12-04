package com.ahorra.feature.session.web;

import com.ahorra.client.dto.response.LogoutResponse;
import com.ahorra.feature.session.service.LogoutService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Endpoint that signs the current user out. */
@AllArgsConstructor
@RestController
@RequestMapping("${app.title}/logout")
@Tag(name = "Logout API", description = "Resource for managing user logout")
public class LogoutControl {

    private final LogoutService logoutService;

    @PostMapping("/user")
    public ResponseEntity<LogoutResponse> logout(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "").trim();
        LogoutResponse response = logoutService.logout(token);
        return ResponseEntity.ok(response);
    }
}
