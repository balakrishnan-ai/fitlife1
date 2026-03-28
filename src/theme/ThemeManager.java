package theme;

import javax.swing.*;
import java.awt.*;

/**
 * Professional Theme Manager for FitLife
 * Supports Light and Dark themes with modern color schemes
 */
public class ThemeManager {
    
    // LIGHT THEME COLORS
    public static class LightTheme {
        public static final Color PRIMARY = new Color(41, 128, 185);      // Professional Blue
        public static final Color SECONDARY = new Color(52, 152, 219);    // Light Blue
        public static final Color ACCENT = new Color(26, 188, 156);       // Turquoise
        public static final Color SUCCESS = new Color(46, 204, 113);      // Green
        public static final Color WARNING = new Color(241, 196, 15);      // Yellow
        public static final Color DANGER = new Color(231, 76, 60);        // Red
        public static final Color BACKGROUND = new Color(236, 240, 241);  // Light Gray
        public static final Color SURFACE = new Color(255, 255, 255);     // White
        public static final Color TEXT_PRIMARY = new Color(44, 62, 80);   // Dark Gray
        public static final Color TEXT_SECONDARY = new Color(127, 140, 141); // Medium Gray
        public static final Color BORDER = new Color(189, 195, 199);      // Light Border
        public static final Color HOVER = new Color(236, 240, 241);       // Hover State
        public static final Color CARD_SHADOW = new Color(0, 0, 0, 10);   // Shadow
    }
    
    // DARK THEME COLORS
    public static class DarkTheme {
        public static final Color PRIMARY = new Color(52, 152, 219);      // Light Blue
        public static final Color SECONDARY = new Color(41, 128, 185);    // Darker Blue
        public static final Color ACCENT = new Color(26, 188, 156);       // Turquoise
        public static final Color SUCCESS = new Color(46, 204, 113);      // Green
        public static final Color WARNING = new Color(241, 196, 15);      // Yellow
        public static final Color DANGER = new Color(231, 76, 60);        // Red
        public static final Color BACKGROUND = new Color(27, 29, 35);     // Dark Background
        public static final Color SURFACE = new Color(40, 43, 54);        // Dark Surface
        public static final Color TEXT_PRIMARY = new Color(243, 244, 246);// Light Text
        public static final Color TEXT_SECONDARY = new Color(188, 193, 200); // Medium Text
        public static final Color BORDER = new Color(55, 59, 76);         // Dark Border
        public static final Color HOVER = new Color(55, 59, 76);          // Hover State
        public static final Color CARD_SHADOW = new Color(0, 0, 0, 30);   // Shadow
    }
    
    // Current Theme
    private static boolean isDarkMode = false;
    
    public static Color getPrimary() {
        return isDarkMode ? DarkTheme.PRIMARY : LightTheme.PRIMARY;
    }
    
    public static Color getSecondary() {
        return isDarkMode ? DarkTheme.SECONDARY : LightTheme.SECONDARY;
    }
    
    public static Color getAccent() {
        return isDarkMode ? DarkTheme.ACCENT : LightTheme.ACCENT;
    }
    
    public static Color getSuccess() {
        return isDarkMode ? DarkTheme.SUCCESS : LightTheme.SUCCESS;
    }
    
    public static Color getWarning() {
        return isDarkMode ? DarkTheme.WARNING : LightTheme.WARNING;
    }
    
    public static Color getDanger() {
        return isDarkMode ? DarkTheme.DANGER : LightTheme.DANGER;
    }
    
    public static Color getBackground() {
        return isDarkMode ? DarkTheme.BACKGROUND : LightTheme.BACKGROUND;
    }
    
    public static Color getSurface() {
        return isDarkMode ? DarkTheme.SURFACE : LightTheme.SURFACE;
    }
    
    public static Color getTextPrimary() {
        return isDarkMode ? DarkTheme.TEXT_PRIMARY : LightTheme.TEXT_PRIMARY;
    }
    
    public static Color getTextSecondary() {
        return isDarkMode ? DarkTheme.TEXT_SECONDARY : LightTheme.TEXT_SECONDARY;
    }
    
    public static Color getBorder() {
        return isDarkMode ? DarkTheme.BORDER : LightTheme.BORDER;
    }
    
    public static Color getHover() {
        return isDarkMode ? DarkTheme.HOVER : LightTheme.HOVER;
    }
    
    public static Color getCardShadow() {
        return isDarkMode ? DarkTheme.CARD_SHADOW : LightTheme.CARD_SHADOW;
    }
    
    public static void setDarkMode(boolean dark) {
        isDarkMode = dark;
    }
    
    public static boolean isDarkMode() {
        return isDarkMode;
    }
    
    // FONTS
    public static class Fonts {
        public static final Font TITLE_LARGE = new Font("Segoe UI", Font.BOLD, 28);
        public static final Font TITLE_MEDIUM = new Font("Segoe UI", Font.BOLD, 22);
        public static final Font TITLE_SMALL = new Font("Segoe UI", Font.BOLD, 18);
        public static final Font SUBTITLE = new Font("Segoe UI", Font.BOLD, 14);
        public static final Font BODY_LARGE = new Font("Segoe UI", Font.PLAIN, 14);
        public static final Font BODY = new Font("Segoe UI", Font.PLAIN, 12);
        public static final Font BODY_SMALL = new Font("Segoe UI", Font.PLAIN, 11);
        public static final Font MONOSPACE = new Font("Courier New", Font.PLAIN, 12);
    }
}
