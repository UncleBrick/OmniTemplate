/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate.constants;

/**
 * Centralized repository for application-wide metadata and strings.
 * Adheres to DRY by ensuring all UI text and resource paths are defined in one place.
 */
public final class AppConstants {

    // --- Application Metadata ---
    public static final String APP_TITLE = "Edit This";
    public static final String APP_VERSION = "1.0-SNAPSHOT";

    // --- Resource Paths (Classpath relative) ---
    public static final String ICON_PATH = "/images/icon/app-icon.png";
    public static final String SOUND_DIR = "/sounds/";
    public static final String IMAGE_DIR = "/images/";

    // --- Menu Strings ---
    public static final String MENU_FILE = MenuConstants.FILE;
    public static final String MENU_ITEM_EXIT = MenuConstants.EXIT;



    // --- UI Labels ---
    public static final String LABEL_READY = StatusConstants.READY;

    private AppConstants() {
        // Private constructor for utility class
    }
}