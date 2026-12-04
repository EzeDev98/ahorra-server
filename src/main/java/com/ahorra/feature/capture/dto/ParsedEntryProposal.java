package com.ahorra.feature.capture.dto;

import com.ahorra.feature.capture.enums.FlowDirection;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** A validated proposal built from the user's input, with ids set only for names that matched. */
public record ParsedEntryProposal(
        Long rawEntryId,
        FlowDirection flow,
        LocalDate entryDate,
        String vendor,
        Long categoryId,
        String categoryName,
        Long accountId,
        String accountName,
        List<ParsedItem> items,
        BigDecimal totalAmount
) {
}
