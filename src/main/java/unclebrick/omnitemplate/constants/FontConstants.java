/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate.constants;

/**
 * Centralized repository for UI font settings.
 * Adheres to DRY by ensuring font sizes are defined in only one location.
 */
public final class FontConstants {

    // The default font size used across the application
    public static final int DEFAULT_SIZE = 14;

    // The family name for the bundled Inter font
    public static final String FAMILY_INTER = "Inter";

    private FontConstants() {
        // Private constructor to prevent instantiation (Utility Class)
    }
}