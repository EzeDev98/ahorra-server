package com.ahorra.feature.accounting.service;

import com.ahorra.feature.accounting.dto.PostEntryRequest;
import com.ahorra.feature.accounting.model.LedgerEntry;

/** Posts balanced double-entry transactions to the ledger. */
public interface LedgerService {

    LedgerEntry postEntry(PostEntryRequest request);
}
