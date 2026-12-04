package com.ahorra.feature.capture.service;

import com.ahorra.feature.capture.dto.ConfirmRequest;
import com.ahorra.feature.capture.dto.PendingEntryResponse;

import java.util.List;

/** Lists, confirms, discards and restores pending entries. */
public interface PendingEntryService {

    List<PendingEntryResponse> listPending(Long userId);

    PendingEntryResponse confirm(Long userId, Long pendingEntryId, ConfirmRequest edits);

    PendingEntryResponse discard(Long userId, Long pendingEntryId);

    PendingEntryResponse restore(Long userId, Long pendingEntryId);
}
