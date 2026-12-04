package com.ahorra.feature.appearance.dto;

import com.ahorra.feature.user.enums.ThemeMode;
import jakarta.validation.constraints.NotNull;

/** The user's saved theme. Null on a read when they have never chosen one. */
public record AppearanceSetting(@NotNull ThemeMode theme) {
}
