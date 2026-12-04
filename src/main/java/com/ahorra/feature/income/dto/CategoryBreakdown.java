package com.ahorra.feature.income.dto;

import java.math.BigDecimal;

/** One category's share of the period's spend and of any overspend. */
public record CategoryBreakdown(
        Long categoryId,
        String categoryName,
        BigDecimal amount,
        BigDecimal shareOfSpendPercent,
        BigDecimal attributedExcess
) {
}
