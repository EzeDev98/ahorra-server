package com.ahorra.feature.day.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Confirmed spend for one closed day. */
public record DaySpend(LocalDate day, BigDecimal spend) {
}
