/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate.helpers;

import unclebrick.omnitemplate.constants.AppConstants;
import javax.imageio.ImageIO;
import java.awt.Image;
import java.io.IOException;
import java.io.InputStream;
import unclebrick.omnitemplate.constants.ResourceConstants;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class ResourceHelper {
    private static final Logger LOGGER = Logger.getLogger(ResourceHelper.class.getName());

    private ResourceHelper() {
        // Private constructor for utility class
    }

    /**
     * Safely loads an Image from the resources folder.
     * @param path The path relative to the resources root (e.g., AppConstants.ICON_PATH)
     * @return The loaded Image, or null if the resource is missing.
     */
    public static Image loadImage(String path) {
        try (InputStream stream = ResourceHelper.class.getResourceAsStream(path)) {
            if (stream == null) {
                LOGGER.log(Level.SEVERE, ResourceConstants.LOAD_ERROR_FORMAT, path);
                return null;
            }
            return ImageIO.read(stream);
        } catch (IOException | IllegalArgumentException e) {
            LOGGER.log(Level.SEVERE, ResourceConstants.LOAD_ERROR_MESSAGE + path, e);
            return null;
        }
    }

    /**
     * Standard method to get the main application icon.
     */
    public static Image getAppIcon() {
        return ResourceHelper.class.getResource(AppConstants.ICON_PATH) == null
                ? null : loadImage(AppConstants.ICON_PATH);
    }
}