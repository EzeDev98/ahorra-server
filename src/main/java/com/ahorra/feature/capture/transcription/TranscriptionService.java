package com.ahorra.feature.capture.transcription;

/** Turns a short voice recording into text. Nothing is stored. */
public interface TranscriptionService {

    String transcribe(byte[] audio, String contentType);
}
