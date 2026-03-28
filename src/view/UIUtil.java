package view;

import util.Constants;

import javax.swing.*;
import java.awt.*;

/**
 * UI Styling Utility
 * Provides helper methods for creating styled Swing components with modern dark theme
 */
public class UIUtil {

    /**
     * Create styled button
     * @param label Button label
     * @return Styled JButton
     */
    public static JButton createStyledButton(String label) {
        JButton button = new JButton(label);
        button.setFont(Constants.FONT_BUTTON);
        button.setBackground(Constants.PRIMARY_COLOR);
        button.setForeground(Constants.TEXT_PRIMARY);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        return button;
    }

    /**
     * Create styled text field
     * @param columns Number of columns
     * @return Styled JTextField
     */
    public static JTextField createStyledTextField(int columns) {
        JTextField text = new JTextField(columns);
        text.setFont(Constants.FONT_REGULAR);
        text.setBackground(Constants.BG_SECONDARY);
        text.setForeground(Constants.TEXT_PRIMARY);
        text.setCaretColor(Constants.TEXT_PRIMARY);
        text.setBorder(BorderFactory.createLineBorder(Constants.BORDER_COLOR, 1));
        text.setMargin(new Insets(5, 5, 5, 5));
        return text;
    }

    /**
     * Create styled password field
     * @param columns Number of columns
     * @return Styled JPasswordField
     */
    public static JPasswordField createStyledPasswordField(int columns) {
        JPasswordField password = new JPasswordField(columns);
        password.setFont(Constants.FONT_REGULAR);
        password.setBackground(Constants.BG_SECONDARY);
        password.setForeground(Constants.TEXT_PRIMARY);
        password.setCaretColor(Constants.TEXT_PRIMARY);
        password.setBorder(BorderFactory.createLineBorder(Constants.BORDER_COLOR, 1));
        password.setMargin(new Insets(5, 5, 5, 5));
        return password;
    }

    /**
     * Create styled label
     * @param text Label text
     * @return Styled JLabel
     */
    public static JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Constants.FONT_REGULAR);
        label.setForeground(Constants.TEXT_PRIMARY);
        return label;
    }

    /**
     * Create styled title label
     * @param text Title text
     * @return Styled title JLabel
     */
    public static JLabel createTitleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Constants.FONT_TITLE);
        label.setForeground(Constants.TEXT_PRIMARY);
        return label;
    }

    /**
     * Create styled heading label
     * @param text Heading text
     * @return Styled heading JLabel
     */
    public static JLabel createHeadingLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Constants.FONT_HEADING);
        label.setForeground(Constants.TEXT_PRIMARY);
        return label;
    }

    /**
     * Create styled combo box
     * @param items Items for combo box
     * @return Styled JComboBox
     */
    public static JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(Constants.FONT_REGULAR);
        combo.setBackground(Constants.BG_SECONDARY);
        combo.setForeground(Constants.TEXT_PRIMARY);
        combo.setOpaque(true);
        return combo;
    }

    /**
     * Create styled panel
     * @return Styled JPanel
     */
    public static JPanel createStyledPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Constants.BG_PRIMARY);
        return panel;
    }

    /**
     * Create styled card panel with border
     * @return Styled card JPanel
     */
    public static JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Constants.BG_SECONDARY);
        panel.setBorder(BorderFactory.createLineBorder(Constants.BORDER_COLOR, 1));
        return panel;
    }

    /**
     * Create styled scroll pane
     * @param component Component to scroll
     * @return Styled JScrollPane
     */
    public static JScrollPane createStyledScrollPane(Component component) {
        JScrollPane scroll = new JScrollPane(component);
        scroll.setBackground(Constants.BG_PRIMARY);
        scroll.getViewport().setBackground(Constants.BG_PRIMARY);
        scroll.setBorder(BorderFactory.createLineBorder(Constants.BORDER_COLOR, 1));
        return scroll;
    }

    /**
     * Create styled table
     * @param data Table data
     * @param columns Column names
     * @return Styled JTable
     */
    public static JTable createStyledTable(Object[][] data, String[] columns) {
        JTable table = new JTable(data, columns);
        table.setFont(Constants.FONT_REGULAR);
        table.setBackground(Constants.BG_SECONDARY);
        table.setForeground(Constants.TEXT_PRIMARY);
        table.setGridColor(Constants.BORDER_COLOR);
        table.setSelectionBackground(Constants.PRIMARY_COLOR);
        table.setSelectionForeground(Constants.TEXT_PRIMARY);
        table.setRowHeight(30);
        table.setEnabled(false); // Read-only by default
        return table;
    }

    /**
     * Show info message dialog
     * @param parent Parent component
     * @param message Message text
     * @param title Dialog title
     */
    public static void showInfoDialog(Component parent, String message, String title) {
        JOptionPane.showMessageDialog(parent, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Show error message dialog
     * @param parent Parent component
     * @param message Error message
     * @param title Dialog title
     */
    public static void showErrorDialog(Component parent, String message, String title) {
        JOptionPane.showMessageDialog(parent, message, title, JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Show warning message dialog
     * @param parent Parent component
     * @param message Warning message
     * @param title Dialog title
     */
    public static void showWarningDialog(Component parent, String message, String title) {
        JOptionPane.showMessageDialog(parent, message, title, JOptionPane.WARNING_MESSAGE);
    }

    /**
     * Show confirmation dialog
     * @param parent Parent component
     * @param message Confirmation message
     * @param title Dialog title
     * @return true if user confirmed, false otherwise
     */
    public static boolean showConfirmDialog(Component parent, String message, String title) {
        int result = JOptionPane.showConfirmDialog(parent, message, title, JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }

    /**
     * Add padding to panel with FlowLayout
     * @param panel Panel to add padding
     */
    public static void addFlowPadding(JPanel panel) {
        FlowLayout layout = (FlowLayout) panel.getLayout();
        layout.setHgap(Constants.PADDING);
        layout.setVgap(Constants.PADDING);
    }

    /**
     * Create empty border with specified size
     * @param padding Padding size in pixels
     * @return Empty border
     */
    public static javax.swing.border.Border createEmptyBorder(int padding) {
        return BorderFactory.createEmptyBorder(padding, padding, padding, padding);
    }
}
