/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate.constants;

import java.io.File;

public final class DataBaseConstants {
    private static final String USER_DIR = System.getProperty("user.dir");
    private static final String DATA_FOLDER = "data";
    private static final String DB_NAME = "omnitemplate.db";

    // Result: jdbc:sqlite:Y:\IdeaProjects\OmniTemplate\data\omnitemplate.db
    public static final String CONNECTION_URL = "jdbc:sqlite:" + USER_DIR + File.separator + DATA_FOLDER + File.separator + DB_NAME;

    private DataBaseConstants() {}
}