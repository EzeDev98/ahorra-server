package com.ahorra.feature.income.dto;

import java.math.BigDecimal;

/** Query result holding confirmed spend for one category. */
public record CategorySpendRow(Long categoryId, BigDecimal amount) {
}
