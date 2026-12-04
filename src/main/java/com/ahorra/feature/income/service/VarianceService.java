package com.ahorra.feature.income.service;

import com.ahorra.feature.income.dto.VarianceResponse;

import java.time.LocalDate;

/** Compares a user's confirmed spend with their income baseline. */
public interface VarianceService {

    VarianceResponse variance(Long userId, LocalDate asOf);
}
