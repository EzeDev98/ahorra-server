package com.ahorra.feature.day.service;

import com.ahorra.feature.day.dto.DayGate;
import com.ahorra.feature.day.dto.DayStatusResponse;

/** Decides whether a user is gated and builds the day status for the client. */
public interface DayGateService {

    DayGate evaluate(Long userId);

    void assertNotGated(Long userId);

    DayStatusResponse status(Long userId);
}
