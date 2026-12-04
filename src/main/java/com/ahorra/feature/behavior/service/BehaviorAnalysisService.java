package com.ahorra.feature.behavior.service;

import com.ahorra.feature.behavior.calc.TrendAnalyzer.TrendResult;

import java.time.LocalDate;
import java.util.Optional;

/** Recomputes a user's baselines and habits and works out their spending trend. */
public interface BehaviorAnalysisService {

    void refresh(Long userId, LocalDate asOf);

    Optional<TrendResult> trend(Long userId, LocalDate asOf);
}
