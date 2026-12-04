package com.ahorra.feature.behavior.dto;

import com.ahorra.feature.behavior.enums.DayType;

import java.math.BigDecimal;
import java.time.LocalDate;

/** One spending baseline as shown to the client. */
public record BaselineView(
        String category,
        int windowDays,
        DayType dayType,
        BigDecimal mean,
        BigDecimal stdDev,
        int sampleDays,
        BigDecimal confidence,
        LocalDate computedThrough
) {
}
