package com.ahorra.feature.report.service;

import com.ahorra.feature.report.dto.AmbientResponse;

/** Builds the running total shown for the current day. */
public interface AmbientService {

    AmbientResponse today(Long userId);
}
