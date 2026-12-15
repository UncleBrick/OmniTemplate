/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate.constants;

/**
 * MenuConstants defines the top-level menu structure mimicking Microsoft Office 2021.
 * This centralizes all menu labels to ensure consistency and adhere to the
 * 'no magic strings' architectural rule.
 */
public final class MenuConstants {

    /** The 'File' menu. In the future, clicking this will trigger a 'Backstage' view overlay. */
    public static final String FILE = "File";

    /** The 'Home' menu. The primary hub for most common actions (replacing classic 'Edit'). */
    public static final String HOME = "Home";

    /** The 'Insert' menu. Used for adding items like images to journals or grocery lists. */
    public static final String INSERT = "Insert";

    /** The 'Design' menu. Future home for theming and visual style adjustments. */
    public static final String DESIGN = "Design";

    /** The 'Layout' menu. Future home for page setup, margins, and orientation logic. */
    public static final String LAYOUT = "Layout";

    /** The 'View' menu. Toggles for different calendar views (Yearly, Daily) and UI elements. */
    public static final String VIEW = "View";

    /** The 'Window' menu. Controls which sidebar modules (Journal, To-Do) are active. */
    public static final String WINDOW = "Window";

    /** The 'Help' menu. Standard application assistance and 'About' information. */
    public static final String HELP = "Help";

    /**
     * Private constructor to prevent instantiation.
     */
    public static final String EXIT = "Exit";
    public static final String THEME = "Theme";
    public static final String FOLLOW_SYSTEM = "Follow System";
    public static final String ORIGINAL_DARK = "Original Dark";
    public static final String LIGHT = "FlatLaf Light";
    public static final String DRACULA = "Dracula";
    public static final String NORD = "Nord";
    public static final String ABOUT = "About";

    private MenuConstants() {
        // Hides implicit public constructor
    }
}