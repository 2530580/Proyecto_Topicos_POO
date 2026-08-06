package com.upvictoria.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import com.upvictoria.theme.ThemeManager;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel contentPanel;
    private JPanel sidebar;

    public MainFrame() {
        setTitle("Red Social para Lectores — Equipo 3");
        setSize(950, 650);
        setMinimumSize(new Dimension(750, 550)); // Responsividad de ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        applyTheme();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // Sidebar con diseño de menú navegable
        sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(200, getHeight()));
        sidebar.setBorder(new EmptyBorder(20, 15, 20, 15));

        JLabel brandLabel = new JLabel("📚 ReaderApp");
        brandLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        brandLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(brandLabel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 25)));

        JButton btnFeed = createNavButton(" Feed Principal");
        JButton btnProfile = createNavButton(" Mi Perfil");
        JButton btnSettings = createNavButton(" Configuración");

        sidebar.add(btnFeed);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnProfile);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(btnSettings);

        // CardLayout para intercalar vistas
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        btnFeed.addActionListener(e -> cardLayout.show(contentPanel, "FEED"));
        btnProfile.addActionListener(e -> cardLayout.show(contentPanel, "PROFILE"));
        btnSettings.addActionListener(e -> cardLayout.show(contentPanel, "SETTINGS"));

        add(sidebar, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JButton createNavButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(170, 40));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public void applyTheme() {
        Color bgColor = ThemeManager.getBgColor();
        Color sidebarColor = ThemeManager.getSidebarColor();

        getContentPane().setBackground(bgColor);
        sidebar.setBackground(sidebarColor);
        contentPanel.setBackground(bgColor);

        // Actualizar textos del Sidebar
        for (Component c : sidebar.getComponents()) {
            if (c instanceof JLabel) {
                c.setForeground(ThemeManager.getTextColor());
            }
        }

        contentPanel.removeAll();
        contentPanel.add(new FeedView(), "FEED");
        contentPanel.add(new ProfileView(), "PROFILE");
        contentPanel.add(new SettingsView(this::applyTheme), "SETTINGS");

        contentPanel.revalidate();
        contentPanel.repaint();
    }
}