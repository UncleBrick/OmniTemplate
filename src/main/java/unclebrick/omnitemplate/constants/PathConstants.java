/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate.constants;

import java.io.File;

/**
 * PathConstants defines standard file system locations for application assets.
 * This is crucial for features like the 'Insert' menu, ensuring that user-added
 * images for journals or grocery lists are stored in a predictable location.
 */
public final class PathConstants {

    /** * The directory name for storing user-inserted images.
     * This folder will be created relative to the application's running location.
     */
    public static final String USER_IMAGES_DIR = "user_images";

    /**
     * A helper method to ensure the image directory exists.
     * This would be called during application startup.
     */
    public static void ensureImageDirectoryExists() {
        File dir = new File(USER_IMAGES_DIR);
        if (!dir.exists()) {
            // In a real app, you might log the result of mkdirs()
            dir.mkdirs();
        }
    }

    /**
     * Private constructor to prevent instantiation.
     */
    private PathConstants() {
        // Hides implicit public constructor
    }
}