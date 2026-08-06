package com.upvictoria.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import com.upvictoria.theme.ThemeManager;

public class FeedView extends JPanel {

    public FeedView() {
        setLayout(new BorderLayout(0, 15));
        setOpaque(false);
        setBorder(new EmptyBorder(25, 25, 25, 25));

        // Encabezado
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JLabel title = new JLabel("Feed de la Comunidad");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(ThemeManager.getTextColor());

        JLabel subtitle = new JLabel("Actividad reciente de los lectores a los que sigues");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(120, 120, 120));

        headerPanel.add(title, BorderLayout.NORTH);
        headerPanel.add(subtitle, BorderLayout.SOUTH);
        add(headerPanel, BorderLayout.NORTH);

        // Contenedor de lista
        JPanel feedList = new JPanel();
        feedList.setLayout(new BoxLayout(feedList, BoxLayout.Y_AXIS));
        feedList.setOpaque(false);

        // Publicaciones
        feedList.add(createCard("Gisel Guerrero", "@gisel_g", "Cien años de soledad", "Gabriel García Márquez", "★★★★★", "¡Una obra maestra total! El realismo mágico en su máxima expresión."));
        feedList.add(Box.createRigidArea(new Dimension(0, 15)));
        feedList.add(createCard("Nehemías García", "@nehemias_g", "1984", "George Orwell", "★★★★☆", "Muy vigente y provocador. Un clásico imprescindible para reflexionar."));

        JScrollPane scroll = new JScrollPane(feedList);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);

        add(scroll, BorderLayout.CENTER);
    }

    private JPanel createCard(String user, String handle, String bookTitle, String author, String rating, String review) {
        JPanel card = new JPanel(new BorderLayout(12, 12));
        card.setBackground(ThemeManager.getCardBgColor());
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ThemeManager.isDarkMode ? new Color(50, 50, 50) : new Color(225, 228, 232), 1, true),
            new EmptyBorder(16, 16, 16, 16)
        ));

        // Cabecera de la Tarjeta (Usuario y Rating)
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        userPanel.setOpaque(false);

        JLabel lblUser = new JLabel(user);
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUser.setForeground(ThemeManager.getTextColor());

        JLabel lblHandle = new JLabel(handle);
        lblHandle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblHandle.setForeground(new Color(140, 140, 140));

        userPanel.add(lblUser);
        userPanel.add(lblHandle);

        JLabel lblRating = new JLabel(rating);
        lblRating.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblRating.setForeground(new Color(245, 158, 11));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.add(userPanel, BorderLayout.WEST);
        topBar.add(lblRating, BorderLayout.EAST);

        // Cuerpo de la Tarjeta (Info del Libro y Reseña)
        JPanel bodyPanel = new JPanel(new BorderLayout(0, 6));
        bodyPanel.setOpaque(false);

        JLabel lblBook = new JLabel(bookTitle + " — " + author);
        lblBook.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblBook.setForeground(new Color(99, 102, 241)); // Accent Color

        JLabel lblReview = new JLabel("<html><body style='width: 450px;'>" + review + "</body></html>");
        lblReview.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblReview.setForeground(ThemeManager.getTextColor());

        bodyPanel.add(lblBook, BorderLayout.NORTH);
        bodyPanel.add(lblReview, BorderLayout.CENTER);

        card.add(topBar, BorderLayout.NORTH);
        card.add(bodyPanel, BorderLayout.CENTER);

        return card;
    }
}