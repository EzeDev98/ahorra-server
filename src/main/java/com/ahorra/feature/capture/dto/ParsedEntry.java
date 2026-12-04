package com.ahorra.feature.capture.dto;

import java.util.List;

/** Raw, unvalidated output of the entry parser. */
public record ParsedEntry(
        String flow,
        String entryDate,
        String vendor,
        String categoryName,
        String accountName,
        List<ParsedItem> items
) {
}
