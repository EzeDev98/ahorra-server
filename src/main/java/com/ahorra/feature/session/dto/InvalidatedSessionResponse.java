package com.ahorra.feature.session.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Result of closing a user's session. */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InvalidatedSessionResponse {
    private int status;
    private String message;
}
