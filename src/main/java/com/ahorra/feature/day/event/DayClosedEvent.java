package com.ahorra.feature.day.event;

import java.time.LocalDate;

/** Published when a day closes. Marked retroactive when the day had been suspended first. */
public record DayClosedEvent(Long userId, LocalDate day, boolean retroactive) {
}
