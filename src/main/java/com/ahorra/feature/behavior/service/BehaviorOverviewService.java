package com.ahorra.feature.behavior.service;

import com.ahorra.feature.behavior.dto.BehaviorOverview;

/** Builds the behavior overview shown to the user. */
public interface BehaviorOverviewService {

    BehaviorOverview overview(Long userId);
}
