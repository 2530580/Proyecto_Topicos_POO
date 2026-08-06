package com.upvictoria;

import javax.swing.SwingUtilities;
import com.upvictoria.views.MainFrame;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}