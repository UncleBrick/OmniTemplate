/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate;

import unclebrick.omnitemplate.gui.OmniTemplateMainFrame;
import unclebrick.omnitemplate.helpers.ThemeHelper;
import javax.swing.SwingUtilities;

/**
 * The system entry point. Handles environment setup before launching the UI.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Initialize environment (Fonts, OS Theme Detection)


        // 2. Launch the UI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            ThemeHelper.setupTheme();
            OmniTemplateMainFrame frame = new OmniTemplateMainFrame();
            frame.setVisible(true);
        });
    }
}