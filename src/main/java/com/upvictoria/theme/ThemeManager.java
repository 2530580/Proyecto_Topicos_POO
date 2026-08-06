package com.upvictoria.theme;

import java.awt.Color;

public class ThemeManager {
    public static boolean isDarkMode = false;

    public static Color BG_LIGHT = new Color(245, 247, 250);
    public static Color CARD_BG_LIGHT = Color.WHITE;
    public static Color TEXT_LIGHT = new Color(33, 37, 41);
    public static Color SIDEBAR_LIGHT = new Color(230, 235, 242);

    public static Color BG_DARK = new Color(18, 18, 18);
    public static Color CARD_BG_DARK = new Color(30, 30, 30);
    public static Color TEXT_DARK = new Color(240, 240, 240);
    public static Color SIDEBAR_DARK = new Color(24, 24, 24);

    public static Color getBgColor() { return isDarkMode ? BG_DARK : BG_LIGHT; }
    public static Color getCardBgColor() { return isDarkMode ? CARD_BG_DARK : CARD_BG_LIGHT; }
    public static Color getTextColor() { return isDarkMode ? TEXT_DARK : TEXT_LIGHT; }
    public static Color getSidebarColor() { return isDarkMode ? SIDEBAR_DARK : SIDEBAR_LIGHT; }
}