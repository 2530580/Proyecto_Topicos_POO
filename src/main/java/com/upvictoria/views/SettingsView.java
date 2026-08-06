package com.upvictoria.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import com.upvictoria.theme.ThemeManager;

public class SettingsView extends JPanel {
    public SettingsView(Runnable onThemeChange) {
        setLayout(new FlowLayout(FlowLayout.LEFT));
        setOpaque(false);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        JCheckBox toggleDarkMode = new JCheckBox("Activar Modo Oscuro");
        toggleDarkMode.setSelected(ThemeManager.isDarkMode);
        toggleDarkMode.setFont(new Font("Arial", Font.PLAIN, 16));
        toggleDarkMode.setForeground(ThemeManager.getTextColor());
        toggleDarkMode.setOpaque(false);

        toggleDarkMode.addActionListener(e -> {
            ThemeManager.isDarkMode = toggleDarkMode.isSelected();
            onThemeChange.run();
        });

        add(toggleDarkMode);
    }
}