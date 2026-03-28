package theme;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * UI Styling Utilities for FitLife
 * Provides styled components and utilities for consistent UI design
 */
public class UIStyler {
    
    // Creates a styled button with rounded corners
    public static JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2d.setColor(new Color(
                        Math.max(0, backgroundColor.getRed() - 30),
                        Math.max(0, backgroundColor.getGreen() - 30),
                        Math.max(0, backgroundColor.getBlue() - 30)
                    ));
                } else if (getModel().isArmed() || getModel().isSelected()) {
                    g2d.setColor(backgroundColor);
                } else {
                    g2d.setColor(backgroundColor);
                }
                
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                super.paintComponent(g);
            }
        };
        
        button.setFont(ThemeManager.Fonts.SUBTITLE);
        button.setForeground(Color.WHITE);
        button.setBackground(backgroundColor);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setBorder(null);
        button.setPreferredSize(new Dimension(120, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    // Creates a primary action button
    public static JButton createPrimaryButton(String text) {
        return createStyledButton(text, ThemeManager.getPrimary());
    }
    
    // Creates a secondary action button
    public static JButton createSecondaryButton(String text) {
        return createStyledButton(text, ThemeManager.getSecondary());
    }
    
    // Creates a danger action button
    public static JButton createDangerButton(String text) {
        return createStyledButton(text, ThemeManager.getDanger());
    }
    
    // Creates a success action button
    public static JButton createSuccessButton(String text) {
        return createStyledButton(text, ThemeManager.getSuccess());
    }
    
    // Creates styled text field
    public static JTextField createStyledTextField(String placeholder) {
        JTextField field = new JTextField(placeholder) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw background with rounded corners
                g2d.setColor(ThemeManager.getSurface());
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                
                // Draw border
                g2d.setColor(ThemeManager.getBorder());
                g2d.setStroke(new BasicStroke(1f));
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
                
                super.paintComponent(g);
            }
        };
        
        field.setFont(ThemeManager.Fonts.BODY);
        field.setForeground(ThemeManager.getTextPrimary());
        field.setBackground(ThemeManager.getSurface());
        field.setCaretColor(ThemeManager.getPrimary());
        field.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        field.setOpaque(false);
        field.setPreferredSize(new Dimension(250, 40));
        
        return field;
    }
    
    // Creates a card panel (rounded rectangle container)
    public static JPanel createCard(JComponent... components) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw shadow
                g2d.setColor(ThemeManager.getCardShadow());
                g2d.fillRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 10, 10);
                
                // Draw card background
                g2d.setColor(ThemeManager.getSurface());
                g2d.fillRoundRect(0, 0, getWidth() - 2, getHeight() - 2, 10, 10);
                
                // Draw border
                g2d.setColor(ThemeManager.getBorder());
                g2d.setStroke(new BasicStroke(1f));
                g2d.drawRoundRect(0, 0, getWidth() - 2, getHeight() - 2, 10, 10);
            }
        };
        
        card.setLayout(new BorderLayout(10, 10));
        card.setBackground(ThemeManager.getSurface());
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        for (JComponent component : components) {
            card.add(component, BorderLayout.CENTER);
        }
        
        return card;
    }
    
    // Creates a styled label
    public static JLabel createLabel(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }
    
    // Creates a title label
    public static JLabel createTitleLabel(String text) {
        return createLabel(text, ThemeManager.Fonts.TITLE_LARGE, ThemeManager.getTextPrimary());
    }
    
    // Creates a subtitle label
    public static JLabel createSubtitleLabel(String text) {
        return createLabel(text, ThemeManager.Fonts.SUBTITLE, ThemeManager.getTextPrimary());
    }

    // Creates an icon label (emoji or short text) with a circular colored background
    public static JLabel createIconLabel(String iconText, int size, Color background, Color foreground) {
        JLabel label = new JLabel(iconText, SwingConstants.CENTER);
        label.setOpaque(true);
        label.setBackground(background);
        label.setForeground(foreground);
        label.setFont(new Font("Segoe UI", Font.PLAIN, size));
        label.setPreferredSize(new Dimension(size + 12, size + 12));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);
        label.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        return label;
    }
    
    // Creates an icon label with default theme colors
    public static JLabel createIconLabel(String iconText) {
        return createIconLabel(iconText, 22, ThemeManager.getPrimary(), ThemeManager.getTextPrimary());
    }
    
    // Creates a body label
    public static JLabel createBodyLabel(String text) {
        return createLabel(text, ThemeManager.Fonts.BODY, ThemeManager.getTextPrimary());
    }
    
    // Creates a secondary text label
    public static JLabel createSecondaryLabel(String text) {
        return createLabel(text, ThemeManager.Fonts.BODY_SMALL, ThemeManager.getTextSecondary());
    }
    
    // Sets background color for a panel to match current theme
    public static void applyTheme(JPanel panel) {
        panel.setBackground(ThemeManager.getBackground());
        panel.setForeground(ThemeManager.getTextPrimary());
    }
    
    // Creates a gradient panel (optional for advanced styling)
    public static JPanel createGradientPanel(Color color1, Color color2) {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, color1,
                    getWidth(), getHeight(), color2
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    }
    
    // Creates a progress bar with custom styling
    public static JProgressBar createStyledProgressBar() {
        JProgressBar progressBar = new JProgressBar();
        progressBar.setForeground(ThemeManager.getSuccess());
        progressBar.setBackground(ThemeManager.getBackground());
        progressBar.setBorder(BorderFactory.createLineBorder(ThemeManager.getBorder()));
        return progressBar;
    }
    
    // Creates a styled combo box
    public static <T> JComboBox<T> createStyledComboBox(T[] items) {
        JComboBox<T> comboBox = new JComboBox<>(items);
        comboBox.setFont(ThemeManager.Fonts.BODY);
        comboBox.setForeground(ThemeManager.getTextPrimary());
        comboBox.setBackground(ThemeManager.getSurface());
        comboBox.setBorder(BorderFactory.createLineBorder(ThemeManager.getBorder()));
        return comboBox;
    }
    
    // Creates a divider line
    public static JPanel createDivider() {
        JPanel divider = new JPanel();
        divider.setPreferredSize(new Dimension(0, 1));
        divider.setBackground(ThemeManager.getBorder());
        return divider;
    }
}
