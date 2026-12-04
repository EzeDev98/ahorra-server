package com.ahorra.feature.plan.dto;

import java.math.BigDecimal;

/** One share of the plan (needs, wants or savings) with its target, committed amount and room. */
public record PlanBucket(
        String key,
        int sharePercent,
        BigDecimal target,
        BigDecimal committed,
        BigDecimal room,
        BigDecimal observed
) {
}
