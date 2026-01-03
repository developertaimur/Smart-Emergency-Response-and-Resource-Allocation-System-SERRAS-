package gui;

import javax.swing.*;
import java.awt.*;

/**
 * Style Helper for consistent, modern UI styling across all panels
 */
public class StyleHelper {

    // Color Palette - Modern and Professional
    public static final Color PRIMARY_COLOR = new Color(37, 99, 235); // Blue
    public static final Color PRIMARY_DARK = new Color(29, 78, 216);
    public static final Color SECONDARY_COLOR = new Color(16, 185, 129); // Green
    public static final Color ACCENT_COLOR = new Color(249, 115, 22); // Orange
    public static final Color DANGER_COLOR = new Color(239, 68, 68); // Red
    public static final Color WARNING_COLOR = new Color(245, 158, 11); // Amber

    public static final Color BACKGROUND = new Color(249, 250, 251); // Light gray
    public static final Color CARD_BACKGROUND = Color.WHITE;
    public static final Color DARK_BACKGROUND = new Color(17, 24, 39);
    public static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    public static final Color TEXT_SECONDARY = new Color(107, 114, 128);

    // Priority Colors
    public static final Color PRIORITY_CRITICAL = new Color(220, 38, 38);
    public static final Color PRIORITY_HIGH = new Color(249, 115, 22);
    public static final Color PRIORITY_MEDIUM = new Color(234, 179, 8);
    public static final Color PRIORITY_LOW = new Color(34, 197, 94);

    // Fonts
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_REGULAR = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 14);

    // Borders
    public static final int BORDER_RADIUS = 10;
    public static final int PADDING = 15;

    /**
     * Create a styled button
     */
    public static JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(FONT_REGULAR);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }

    /**
     * Create a primary button
     */
    public static JButton createPrimaryButton(String text) {
        return createStyledButton(text, PRIMARY_COLOR);
    }

    /**
     * Create a success button
     */
    public static JButton createSuccessButton(String text) {
        return createStyledButton(text, SECONDARY_COLOR);
    }

    /**
     * Create a danger button
     */
    public static JButton createDangerButton(String text) {
        return createStyledButton(text, DANGER_COLOR);
    }

    /**
     * Create a warning button
     */
    public static JButton createWarningButton(String text) {
        return createStyledButton(text, WARNING_COLOR);
    }

    /**
     * Create a styled label
     */
    public static JLabel createLabel(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }

    /**
     * Create a title label
     */
    public static JLabel createTitleLabel(String text) {
        return createLabel(text, FONT_TITLE, TEXT_PRIMARY);
    }

    /**
     * Create a heading label
     */
    public static JLabel createHeadingLabel(String text) {
        return createLabel(text, FONT_HEADING, TEXT_PRIMARY);
    }

    /**
     * Create a styled text field
     */
    public static JTextField createStyledTextField() {
        JTextField textField = new JTextField();
        textField.setFont(FONT_REGULAR);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(209, 213, 219), 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        return textField;
    }

    /**
     * Create a styled text area
     */
    public static JTextArea createStyledTextArea() {
        JTextArea textArea = new JTextArea();
        textArea.setFont(FONT_REGULAR);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(209, 213, 219), 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        return textArea;
    }

    /**
     * Create a styled combo box
     */
    public static JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> comboBox = new JComboBox<>(items);
        comboBox.setFont(FONT_REGULAR);
        comboBox.setBackground(Color.WHITE);
        return comboBox;
    }

    /**
     * Create a card panel with shadow effect
     */
    public static JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(CARD_BACKGROUND);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(229, 231, 235), 1),
                BorderFactory.createEmptyBorder(PADDING, PADDING, PADDING, PADDING)));
        return panel;
    }

    /**
     * Create a titled card panel
     */
    public static JPanel createTitledCardPanel(String title) {
        JPanel panel = createCardPanel();
        panel.setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = createHeadingLabel(title);
        panel.add(titleLabel, BorderLayout.NORTH);

        return panel;
    }

    /**
     * Get priority color
     */
    public static Color getPriorityColor(String priority) {
        switch (priority) {
            case "Critical":
                return PRIORITY_CRITICAL;
            case "High":
                return PRIORITY_HIGH;
            case "Medium":
                return PRIORITY_MEDIUM;
            case "Low":
                return PRIORITY_LOW;
            default:
                return TEXT_SECONDARY;
        }
    }

    /**
     * Create a status badge label
     */
    public static JLabel createBadgeLabel(String text, Color bgColor) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_SMALL);
        label.setForeground(Color.WHITE);
        label.setOpaque(true);
        label.setBackground(bgColor);
        label.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        return label;
    }
}
