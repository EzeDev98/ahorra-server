package com.ahorra.feature.accounting.dto;

import java.time.LocalDate;
import java.util.List;

/** A complete proposal to post to the ledger, built by the server from a confirmed pending entry. */
public record PostEntryRequest(
        Long userId,
        Long categoryId,
        LocalDate entryDate,
        String description,
        List<PostEntryLine> lines
) {
}
