package com.ahorra.feature.capture.service;

import com.ahorra.feature.capture.dto.CaptureRequest;
import com.ahorra.feature.capture.dto.PendingEntryResponse;

import java.util.List;

/** Stores the user's input, parses it and stages the result as pending entries. */
public interface CaptureService {

    List<PendingEntryResponse> capture(Long userId, CaptureRequest request);
}
