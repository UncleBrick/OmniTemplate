/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate.constants;

import java.awt.Color;

/**
 * Manages the color palette for the application.
 * Adheres to "no magic" by naming specific dark tones.
 */
public final class ThemeConstants {

    // Matches your Windows 11 Desktop exactly (Pitch Black)
    public static final Color PITCH_BLACK = new Color(0, 0, 0);

    // Matches the Chrome Browser background ($202124 / 32, 33, 36)
    public static final Color CHROME_DARK = new Color(32, 33, 36);

    // A mid-point for sidebars to provide subtle depth
    public static final Color DEEP_CHARCOAL = new Color(24, 24, 24);

    public static final String DEFAULT_FONT_KEY = "defaultFont";
    public static final String DESKTOP_BACKGROUND_KEY = "Desktop.background";
    public static final String PANEL_BACKGROUND_KEY = "Panel.background";
    public static final String SETUP_FAILURE_MESSAGE = "Look and feel setup failed";

    private ThemeConstants() {}
}