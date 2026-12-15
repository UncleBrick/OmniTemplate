/*
 * OmniTemplate
 * Copyright (C) 2026 Richard "Uncle Brick" Tester
 * SPDX-License-Identifier: GPL-3.0-or-later
 * See LICENSE and COPYRIGHT for terms.
 */

package unclebrick.omnitemplate.gui;

import unclebrick.omnitemplate.constants.AppConstants;
import unclebrick.omnitemplate.constants.FrameConstants;
import unclebrick.omnitemplate.constants.LayoutConstants;
import unclebrick.omnitemplate.constants.MenuConstants;
import unclebrick.omnitemplate.helpers.ThemeHelper;
import javax.swing.ButtonGroup;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JOptionPane;
import java.awt.event.WindowEvent;
import java.util.EnumMap;
import unclebrick.omnitemplate.helpers.ResourceHelper;

import javax.swing.BorderFactory;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import unclebrick.omnitemplate.constants.StatusConstants;
import unclebrick.omnitemplate.constants.DialogConstants;
import javax.swing.border.BevelBorder;
import java.awt.BorderLayout;

public class OmniTemplateMainFrame extends JFrame {

    private JDesktopPane desktopPane;
    private JPanel statusBar;
    private JLabel statusLabel;

    public OmniTemplateMainFrame() {
        initComponents();
    }

    private void initComponents() {
        // App Identity
        setTitle(AppConstants.APP_TITLE);
        var icon = ResourceHelper.getAppIcon();
        if (icon != null) setIconImage(icon);

        // Window Behavior
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(FrameConstants.MAIN_FRAME_SIZE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setJMenuBar(createMenuBar());

        // Center Workspace
        desktopPane = new JDesktopPane();
        desktopPane.setOpaque(true);

        add(desktopPane, BorderLayout.CENTER);

        // Status Bar Setup
        setupStatusBar();
        ThemeHelper.setStatusListener(this::setStatus);
    }


    private void setupStatusBar() {
        statusBar = new JPanel();
        statusBar.setBorder(new BevelBorder(BevelBorder.LOWERED));
        statusBar.setPreferredSize(LayoutConstants.STATUS_BAR_SIZE);
        statusBar.setLayout(new BorderLayout());

        statusLabel = new JLabel(StatusConstants.READY);
        statusBar.add(statusLabel, BorderLayout.WEST);

        add(statusBar, BorderLayout.SOUTH);
    }

    public void setStatus(String message) {
        statusLabel.setText(StatusConstants.DISPLAY_FORMAT.formatted(message));
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu(MenuConstants.FILE);
        JMenuItem exit = new JMenuItem(MenuConstants.EXIT);
        exit.addActionListener(e -> dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING)));
        file.add(exit);
        JMenu view = new JMenu(MenuConstants.VIEW);
        JMenu themes = new JMenu(MenuConstants.THEME);
        ButtonGroup group = new ButtonGroup();
        var items = new EnumMap<ThemeHelper.Theme, JRadioButtonMenuItem>(ThemeHelper.Theme.class);
        for (ThemeHelper.Theme theme : ThemeHelper.Theme.values()) {
            var item = new JRadioButtonMenuItem(theme.label, theme == ThemeHelper.selectedTheme());
            items.put(theme, item);
            group.add(item);
            themes.add(item);
            item.addActionListener(e -> {
                ThemeHelper.select(theme);
                items.get(ThemeHelper.selectedTheme()).setSelected(true);
            });
        }
        view.add(themes);
        JMenu help = new JMenu(MenuConstants.HELP);
        JMenuItem about = new JMenuItem(MenuConstants.ABOUT);
        about.addActionListener(e -> JOptionPane.showMessageDialog(this,
                DialogConstants.ABOUT_FORMAT.formatted(AppConstants.APP_TITLE, AppConstants.APP_VERSION),
                MenuConstants.ABOUT, JOptionPane.INFORMATION_MESSAGE));
        help.add(about);
        menuBar.add(file);
        menuBar.add(view);
        menuBar.add(help);
        return menuBar;
    }
}
