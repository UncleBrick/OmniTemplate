/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate.helpers;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.fonts.inter.FlatInterFont;
import com.formdev.flatlaf.intellijthemes.FlatDraculaIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatNordIJTheme;
import com.jthemedetecor.OsThemeDetector;
import unclebrick.omnitemplate.constants.FontConstants;
import unclebrick.omnitemplate.constants.MenuConstants;
import unclebrick.omnitemplate.constants.ThemeConstants;
import unclebrick.omnitemplate.constants.StatusConstants;
import javax.swing.JDesktopPane;
import javax.swing.LookAndFeel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.ColorUIResource;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import java.awt.Window;
import java.util.function.Consumer;

/** Theme operations run on the Swing event dispatch thread. */
public final class ThemeHelper {
    public enum Theme {
        SYSTEM(MenuConstants.FOLLOW_SYSTEM), DARK(MenuConstants.ORIGINAL_DARK),
        LIGHT(MenuConstants.LIGHT), DRACULA(MenuConstants.DRACULA), NORD(MenuConstants.NORD);
        public final String label;
        Theme(String label) { this.label = label; }
    }
    private static Theme selected = Theme.SYSTEM;
    private static OsThemeDetector detector;
    private static Consumer<String> status = message -> {};
    private ThemeHelper() {}
    public static Theme selectedTheme() { return selected; }
    public static void setStatusListener(Consumer<String> listener) { status = listener; }
    public static void setupTheme() {
        FlatInterFont.install();
        try { detector = OsThemeDetector.getDetector(); }
        catch (RuntimeException | LinkageError e) { System.err.println(e); }
        if (!apply(Theme.SYSTEM)) apply(Theme.DARK);
        if (detector != null) {
            try { detector.registerListener(dark -> SwingUtilities.invokeLater(() -> {
                if (selected == Theme.SYSTEM) select(Theme.SYSTEM);
            })); } catch (RuntimeException | LinkageError e) { System.err.println(e); }
        }
    }
    public static boolean select(Theme theme) {
        boolean success = apply(theme);
        if (success) selected = theme;
        status.accept((success ? StatusConstants.THEME_SUCCESS : StatusConstants.THEME_FAILURE).formatted(theme.label));
        return success;
    }
    private static boolean apply(Theme theme) {
        LookAndFeel previous = UIManager.getLookAndFeel();
        Object previousBackground = UIManager.get(ThemeConstants.DESKTOP_BACKGROUND_KEY);
        try {
            UIManager.put(ThemeConstants.DESKTOP_BACKGROUND_KEY, null);
            boolean dark = theme == Theme.DARK || (theme == Theme.SYSTEM && (detector == null || detector.isDark()));
            boolean ok = switch (theme) {
                case SYSTEM, DARK, LIGHT -> dark ? FlatDarkLaf.setup() : FlatLightLaf.setup();
                case DRACULA -> FlatDraculaIJTheme.setup();
                case NORD -> FlatNordIJTheme.setup();
            };
            if (!ok) throw new IllegalStateException(ThemeConstants.SETUP_FAILURE_MESSAGE);
            UIManager.put(ThemeConstants.DEFAULT_FONT_KEY, new Font(FlatInterFont.FAMILY, Font.PLAIN, FontConstants.DEFAULT_SIZE));
            if (dark) {
                UIManager.put(ThemeConstants.DESKTOP_BACKGROUND_KEY,
                        new ColorUIResource(ThemeConstants.CHROME_DARK));
            }
            refreshWindows();
            return true;
        } catch (Exception | LinkageError e) {
            System.err.println(e);
            try {
                UIManager.put(ThemeConstants.DESKTOP_BACKGROUND_KEY, null);
                if (previous != null) UIManager.setLookAndFeel(previous);
                UIManager.put(ThemeConstants.DESKTOP_BACKGROUND_KEY, previousBackground);
                refreshWindows();
            }
            catch (Exception restoreError) { System.err.println(restoreError); }
            return false;
        }
    }
    private static void refreshWindows() {
        for (Window window : Window.getWindows()) {
            SwingUtilities.updateComponentTreeUI(window);
            refreshDesktopBackground(window);
            window.repaint();
        }
    }

    private static void refreshDesktopBackground(Component component) {
        if (component instanceof JDesktopPane desktop) {
            Color background = UIManager.getColor(ThemeConstants.DESKTOP_BACKGROUND_KEY);
            if (background == null) {
                background = UIManager.getColor(ThemeConstants.PANEL_BACKGROUND_KEY);
            }
            if (background != null) desktop.setBackground(new ColorUIResource(background));
        }
        if (component instanceof Container container) {
            for (Component child : container.getComponents()) refreshDesktopBackground(child);
        }
    }
}
