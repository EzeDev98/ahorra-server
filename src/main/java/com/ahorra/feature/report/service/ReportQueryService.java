package com.ahorra.feature.report.service;

import com.ahorra.feature.report.dto.DailyReportResponse;
import com.ahorra.feature.report.dto.DailyReportSummary;

import java.time.LocalDate;
import java.util.List;

/** Reads stored reports: one day, the latest, or a history range. */
public interface ReportQueryService {

    DailyReportResponse forDay(Long userId, LocalDate day);

    DailyReportResponse latest(Long userId);

    List<DailyReportSummary> history(Long userId, LocalDate from, LocalDate to);
}
