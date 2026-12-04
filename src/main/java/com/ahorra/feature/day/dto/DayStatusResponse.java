package com.ahorra.feature.day.dto;

import com.ahorra.feature.capture.dto.PendingEntryResponse;
import com.ahorra.feature.day.enums.GateReason;

import java.time.LocalDate;
import java.util.List;

/** The gate state and pending cards the client needs each time the app opens. */
public record DayStatusResponse(
        boolean gated,
        GateReason reason,
        LocalDate day,
        int otherDaysRemaining,
        String hardGateTime,
        List<PendingEntryResponse> pending
) {
}
