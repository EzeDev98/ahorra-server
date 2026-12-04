package com.ahorra.client.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Message internal-auth-server returns after a phone verification request. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActivationResponse {
    private String message;
}
