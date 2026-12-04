package com.ahorra.feature.report.service;

import java.time.LocalDate;

/** Generates the daily report for closed days that do not have one yet. */
public interface DailyReportService {

    void generateIfMissing(Long userId, LocalDate day);

    void generateMissing(Long userId);
}
