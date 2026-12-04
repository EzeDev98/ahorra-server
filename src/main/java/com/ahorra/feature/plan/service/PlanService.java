package com.ahorra.feature.plan.service;

import com.ahorra.feature.plan.dto.PlanResponse;

/** Builds the user's current spending plan. */
public interface PlanService {

    PlanResponse currentPlan(Long userId);
}
