package com.ahorra.feature.day.service;

import java.time.LocalDate;

/** Closes or suspends a user's days and reports whether a day is closed. */
public interface DayCloseService {

    void catchUp(Long userId, LocalDate through);

    boolean isClosed(Long userId, LocalDate day);
}
