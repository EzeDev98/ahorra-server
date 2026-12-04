package com.ahorra.feature.income.service;

import com.ahorra.feature.income.dto.IncomeRequest;
import com.ahorra.feature.income.dto.IncomeResponse;

import java.util.List;

/** Reads a user's income records and sets a new income range. */
public interface IncomeService {

    IncomeResponse getCurrent(Long userId);

    List<IncomeResponse> getHistory(Long userId);

    IncomeResponse setIncome(Long userId, IncomeRequest request);
}
