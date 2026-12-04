package com.ahorra.feature.capture.parser;

import com.ahorra.feature.capture.dto.ParsedEntry;

import java.util.List;

/** Turns a natural-language entry into structured data. Implementations only extract. */
public interface EntryParser {
    List<ParsedEntry> parse(ParseContext context);
}
