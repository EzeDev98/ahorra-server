package com.ahorra.feature.report.dto;

import java.math.BigDecimal;

/** One category's spend in a report. */
public record CategoryLine(String name, BigDecimal amount, BigDecimal sharePercent, BigDecimal attributedExcess) {
}
