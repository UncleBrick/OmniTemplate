/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate.constants;

/**
 * WizardConstants defines the supported data storage backend types.
 * These constants will be used by future setup wizards to determine
 * how the application persists data (e.g., relational DB vs. flat files).
 */
public final class WizardConstants {

    /** Represents a structured SQL database backend (e.g., SQLite). */
    public static final String BACKEND_SQL = "Relational Database (SQLite)";

    /** Represents a flat-file JSON backend using Gson. */
    public static final String BACKEND_JSON = "JSON File";

    /** Represents a flat-file XML backend. */
    public static final String BACKEND_XML = "XML File";

    /** Represents a flat-file YAML backend. */
    public static final String BACKEND_YAML = "YAML File";

    /**
     * Private constructor to prevent instantiation.
     */
    private WizardConstants() {
        // Hides implicit public constructor
    }
}