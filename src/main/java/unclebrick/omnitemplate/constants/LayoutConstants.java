/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate.constants;

import java.awt.Color;
import java.awt.Dimension;

/**
 * Centralized repository for UI layout measurements and custom colors.
 * Adheres to SOLID by isolating structural dimensions from application logic.
 */
public final class LayoutConstants {

    // --- Padding and Borders ---
    public static final int PADDING_ZERO = 0;
    public static final int BORDER_THICKNESS = 1;

    // --- Sidebar Dimensions ---
    public static final int SIDEBAR_WIDTH = 380;
    public static final Dimension SIDEBAR_SIZE = new Dimension(SIDEBAR_WIDTH, PADDING_ZERO);

    // --- Status Bar Dimensions ---
    public static final int STATUS_BAR_HEIGHT = 25;
    public static final Dimension STATUS_BAR_SIZE = new Dimension(PADDING_ZERO, STATUS_BAR_HEIGHT);

    // --- Custom Colors (Non-Standard UI Elements) ---
    // Using the specific RGB values from your original UIConstants
    public static final Color COLOR_WORK_HOURS = new Color(60, 60, 65);
    public static final Color COLOR_REST_HOURS = new Color(80, 80, 85);

    private LayoutConstants() {
        // Private constructor to prevent instantiation (Utility Class)
    }
}