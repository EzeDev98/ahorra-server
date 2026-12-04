package com.ahorra.feature.pin.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/** Whether the user has a PIN, and how long it stays locked if it is locked. */
@Getter
@AllArgsConstructor
public class PinStatusResponse {
    private final boolean pinSet;
    private final boolean locked;
    private final long retryAfterSeconds;
}
