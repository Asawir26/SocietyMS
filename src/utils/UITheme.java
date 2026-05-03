package utils;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * UITheme – central place for all colors, fonts, and reusable Swing helpers.
 * Changing values here updates the entire application appearance.
 */
public class UITheme {

    // ── Color Palette ──────────────────────────────────────────────────────
    public static final Color PRIMARY      = new Color(26, 60, 100);    // deep navy
    public static final Color ACCENT       = new Color(52, 152, 219);   // sky blue
    public static final Color SUCCESS      = new Color(39, 174, 96);    // green
    public static final Color DANGER       = new Color(231, 76, 60);    // red
    public static final Color WARNING      = new Color(230, 126, 34);   // orange
    public static final Color BG_DARK      = new Color(15, 25, 45);     // dark bg
    public static final Color BG_CARD      = new Color(25, 40, 65);     // card bg
    public static final Color BG_FIELD     = new Color(35, 55, 85);     // input bg
    public static final Color TEXT_WHITE   = new Color(240, 245, 255);  // white text
    public static final Color TEXT_MUTED   = new Color(140, 165, 200);  // muted text
    public static final Color BORDER_COLOR = new Color(50, 80, 120);    // borders

    // ── Fonts ──────────────────────────────────────────────────────────────
    public static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD,   26);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD,   16);
    public static final Font FONT_BODY   = new Font("Segoe UI", Font.PLAIN,  14);
    public static final Font FONT_SMALL  = new Font("Segoe UI", Font.PLAIN,  12);
    public static final Font FONT_LABEL  = new Font("Segoe UI", Font.BOLD,   13);

    // ── Reusable component builders ────────────────────────────────────────

    /** Styled primary button */
    public static JButton primaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_LABEL);
        btn.setBackground(ACCENT);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(200, 42));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(PRIMARY);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(ACCENT);
            }
        });
        return btn;
    }

    /** Styled danger (red) button */
    public static JButton dangerButton(String text) {
        JButton btn = primaryButton(text);
        btn.setBackground(DANGER);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(new Color(180, 40, 30));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(DANGER);
            }
        });
        return btn;
    }

    /** Styled success (green) button */
    public static JButton successButton(String text) {
        JButton btn = primaryButton(text);
        btn.setBackground(SUCCESS);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(new Color(30, 130, 70));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(SUCCESS);
            }
        });
        return btn;
    }

    /** Styled text field */
    public static JTextField styledField(int cols) {
        JTextField field = new JTextField(cols);
        field.setFont(FONT_BODY);
        field.setBackground(BG_FIELD);
        field.setForeground(TEXT_WHITE);
        field.setCaretColor(TEXT_WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                new EmptyBorder(6, 10, 6, 10)));
        return field;
    }

    /** Styled password field */
    public static JPasswordField styledPasswordField(int cols) {
        JPasswordField field = new JPasswordField(cols);
        field.setFont(FONT_BODY);
        field.setBackground(BG_FIELD);
        field.setForeground(TEXT_WHITE);
        field.setCaretColor(TEXT_WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                new EmptyBorder(6, 10, 6, 10)));
        return field;
    }

    /** Label in muted color (for field labels) */
    public static JLabel fieldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(TEXT_MUTED);
        return lbl;
    }

    /** Large title label */
    public static JLabel titleLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_TITLE);
        lbl.setForeground(TEXT_WHITE);
        return lbl;
    }

    /** Card panel with rounded look */
    public static JPanel cardPanel() {
        JPanel p = new JPanel();
        p.setBackground(BG_CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                new EmptyBorder(20, 25, 20, 25)));
        return p;
    }

    /** Configure Swing Look-and-Feel to be system native */
    public static void setLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            UIManager.put("OptionPane.background", BG_CARD);
            UIManager.put("Panel.background", BG_CARD);
            UIManager.put("OptionPane.messageForeground", TEXT_WHITE);
        } catch (Exception ignored) {}
    }

    /** Show a styled message dialog */
    public static void showSuccess(Component parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showError(Component parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}
