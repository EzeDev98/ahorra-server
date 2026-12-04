package com.ahorra.feature.report.service;

import com.ahorra.feature.report.dto.ReportFacts;

/** Turns finished, server-computed facts into one paragraph. */
public interface NarrativeWriter {

    String write(ReportFacts facts);
}
