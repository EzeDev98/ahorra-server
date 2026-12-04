package com.ahorra.feature.behavior.enums;

import java.time.DayOfWeek;
import java.time.LocalDate;

/** The kind of day a baseline covers: all days, weekdays or weekends. */
public enum DayType {
    ALL,
    WEEKDAY,
    WEEKEND;

    public boolean matches(LocalDate day) {
        DayOfWeek d = day.getDayOfWeek();
        boolean weekend = d == DayOfWeek.SATURDAY || d == DayOfWeek.SUNDAY;
        return switch (this) {
            case ALL -> true;
            case WEEKEND -> weekend;
            case WEEKDAY -> !weekend;
        };
    }
}
