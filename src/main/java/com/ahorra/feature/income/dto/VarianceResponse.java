package com.ahorra.feature.income.dto;

import com.ahorra.feature.accounting.enums.PeriodType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Spend against the income baseline for the period. Negative variance means under the baseline. */
public record VarianceResponse(
        LocalDate asOf,
        PeriodType periodType,
        LocalDate periodStart,
        LocalDate periodEnd,
        int daysElapsed,
        int daysInPeriod,
        BigDecimal incomeMin,
        BigDecimal incomeMax,
        BigDecimal baseline,
        BigDecimal spend,
        BigDecimal variance,
        List<CategoryBreakdown> categories
) {
}
