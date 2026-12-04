package com.ahorra.feature.appearance.service;

import com.ahorra.feature.user.enums.ThemeMode;

/** Reads and saves a user's theme. */
public interface AppearanceService {

    ThemeMode getTheme(Long userId);

    void setTheme(Long userId, ThemeMode theme);
}
