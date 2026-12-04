package com.ahorra.feature.behavior.dto;

import com.ahorra.feature.behavior.enums.BehaviorMode;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** The user's baselines, habits, trend and how unusual today's spend is. */
public record BehaviorOverview(
        LocalDate asOf,
        BehaviorMode mode,
        int daysObserved,
        int daysUntilJudgment,
        BigDecimal confidence,
        List<BaselineView> baselines,
        List<HabitView> habits,
        TrendView trend,
        BigDecimal todayZScore,
        Boolean todayUnusual
) {
}
