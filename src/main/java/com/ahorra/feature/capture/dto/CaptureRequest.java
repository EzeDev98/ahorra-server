package com.ahorra.feature.capture.dto;

import com.ahorra.feature.capture.enums.EntrySource;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Body of POST /entries/capture: the user's text, its source and an optional idempotency key. */
public record CaptureRequest(
        @NotBlank(message = "Entry text is required")
        @Size(max = 2000, message = "Entry is too long (max 2000 characters)")
        String text,
        EntrySource source,
        @Size(max = 100, message = "clientRequestId is too long")
        String clientRequestId
) {
}
