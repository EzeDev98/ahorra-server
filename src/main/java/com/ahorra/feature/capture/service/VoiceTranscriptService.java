package com.ahorra.feature.capture.service;

import com.ahorra.feature.capture.dto.TranscriptResponse;
import org.springframework.web.multipart.MultipartFile;

/** Turns a voice recording into text for the user to review. */
public interface VoiceTranscriptService {

    TranscriptResponse transcribe(Long userId, MultipartFile audio);
}
