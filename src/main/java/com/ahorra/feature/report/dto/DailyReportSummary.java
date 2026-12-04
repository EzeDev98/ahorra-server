package com.ahorra.feature.report.dto;

import com.ahorra.feature.report.enums.ReportKind;
import com.ahorra.feature.report.enums.ReportVerdict;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Compact report row for history lists. */
public record DailyReportSummary(
        LocalDate date,
        ReportKind kind,
        Integer entryCount,
        BigDecimal daySpend,
        ReportVerdict verdict,
        String summary
) {
}
