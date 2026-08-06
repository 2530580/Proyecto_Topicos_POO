package com.upvictoria.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import com.upvictoria.theme.ThemeManager;

public class ProfileView extends JPanel {
    public ProfileView() {
        setLayout(new BorderLayout());
        setOpaque(false);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Mi Perfil & Biblioteca");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(ThemeManager.getTextColor());

        JLabel info = new JLabel("<html><b>Usuario:</b> Reader_2026<br><b>Libros leídos:</b> 12<br><b>Reseñas:</b> 8</html>");
        info.setFont(new Font("Arial", Font.PLAIN, 14));
        info.setForeground(ThemeManager.getTextColor());

        add(title, BorderLayout.NORTH);
        add(info, BorderLayout.CENTER);
    }
}