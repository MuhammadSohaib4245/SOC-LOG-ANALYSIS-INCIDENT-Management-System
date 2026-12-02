package com.soc.gui;

import com.soc.service.AuthService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.sql.SQLException;

public class LoginFrame extends JFrame {

    private final AuthService authService = new AuthService();

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    private final Color GOLD = new Color(221, 184, 105);
    private final Color BLUE = new Color(55, 174, 255);
    private final Color WHITE = new Color(238, 243, 250);
    private final Color MUTED = new Color(145, 160, 181);

    public LoginFrame() {

        setTitle("NEXUS SOC | Security Operations Center");
        setSize(1250, 780);
        setMinimumSize(new Dimension(950, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        setLocationRelativeTo(null);

        GradientPanel background = new GradientPanel();
        background.setLayout(new BorderLayout());

        background.add(createHeader(), BorderLayout.NORTH);
        background.add(createMainContent(), BorderLayout.CENTER);
        background.add(createFooter(), BorderLayout.SOUTH);

        setContentPane(background);
    }

    // HEADER

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(22, 45, 15, 45));

        JLabel brand = new JLabel("◈  NEXUS SOC");
        brand.setFont(new Font("SansSerif", Font.BOLD, 21));
        brand.setForeground(GOLD);

        JLabel status = new JLabel("●  SECURITY SYSTEM ONLINE");
        status.setFont(new Font("Monospaced", Font.BOLD, 11));
        status.setForeground(new Color(85, 220, 165));

        header.add(brand, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);

        return header;
    }

    // MAIN CONTENT

    private JPanel createMainContent() {

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(10, 55, 10, 55));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.insets = new Insets(15, 25, 15, 25);
        gbc.anchor = GridBagConstraints.CENTER;

        // LEFT SIDE

        JPanel welcomePanel = createWelcomePanel();

        gbc.gridx = 0;
        gbc.weightx = 1.2;
        gbc.fill = GridBagConstraints.BOTH;

        content.add(welcomePanel, gbc);

        // RIGHT SIDE

        JPanel loginCard = createLoginCard();

        gbc.gridx = 1;
        gbc.weightx = 0.8;
        gbc.fill = GridBagConstraints.BOTH;

        content.add(loginCard, gbc);

        return content;
    }

    // WELCOME / BRANDING PANEL

    private JPanel createWelcomePanel() {

        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel eyebrow = new JLabel("NEXT GENERATION SECURITY");
        eyebrow.setFont(new Font("Monospaced", Font.BOLD, 12));
        eyebrow.setForeground(BLUE);
        eyebrow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel(
                "<html>SECURITY<br>" +
                        "OPERATIONS<br>" +
                        "<font color='#DDB869'>CENTER.</font></html>"
        );

        title.setFont(new Font("SansSerif", Font.BOLD, 48));
        title.setForeground(WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "<html>Monitor. Detect. Investigate.<br>" +
                        "A unified environment for security<br>" +
                        "log analysis and incident management.</html>"
        );

        description.setFont(new Font("SansSerif", Font.PLAIN, 16));
        description.setForeground(MUTED);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        ShieldVisual shield = new ShieldVisual();
        shield.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel feature = new JLabel(
                "◈  INTELLIGENT SECURITY MONITORING"
        );

        feature.setFont(new Font("Monospaced", Font.BOLD, 11));
        feature.setForeground(GOLD);
        feature.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(Box.createVerticalStrut(25));
        panel.add(eyebrow);
        panel.add(Box.createVerticalStrut(20));
        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        panel.add(description);
        panel.add(Box.createVerticalStrut(5));
        panel.add(shield);
        panel.add(Box.createVerticalStrut(5));
        panel.add(feature);

        return panel;
    }

    // LOGIN CARD

    private JPanel createLoginCard() {

        RoundedPanel card = new RoundedPanel(28);

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(19, 29, 46));
        card.setBorder(new EmptyBorder(38, 38, 35, 38));

        JLabel smallTitle = new JLabel("SECURE ACCESS");
        smallTitle.setFont(new Font("Monospaced", Font.BOLD, 11));
        smallTitle.setForeground(GOLD);
        smallTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel heading = new JLabel("Welcome back.");
        heading.setFont(new Font("SansSerif", Font.BOLD, 29));
        heading.setForeground(WHITE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Sign in to your SOC workspace");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel userLabel = createFieldLabel("USERNAME");

        usernameField = new JTextField();
        styleInput(usernameField);
        usernameField.setToolTipText("Enter your registered username");

        JLabel passwordLabel = createFieldLabel("PASSWORD");

        passwordField = new JPasswordField();
        styleInput(passwordField);
        passwordField.setToolTipText("Enter your password");

        JCheckBox showPassword = new JCheckBox("Show password");
        showPassword.setOpaque(false);
        showPassword.setForeground(MUTED);
        showPassword.setFont(new Font("SansSerif", Font.PLAIN, 11));
        showPassword.setFocusPainted(false);
        showPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        char defaultEcho = passwordField.getEchoChar();

        showPassword.addActionListener(e -> {
            passwordField.setEchoChar(
                    showPassword.isSelected() ? (char) 0 : defaultEcho
            );
        });

        loginButton = new GlowButton("AUTHENTICATE  →");
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));
        loginButton.addActionListener(e -> loginUser());

        JLabel securityNote = new JLabel(
                "◈  PROTECTED AUTHENTICATION"
        );

        securityNote.setFont(new Font("Monospaced", Font.BOLD, 10));
        securityNote.setForeground(new Color(100, 180, 155));
        securityNote.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(smallTitle);
        card.add(Box.createVerticalStrut(13));
        card.add(heading);
        card.add(Box.createVerticalStrut(8));
        card.add(subtitle);

        card.add(Box.createVerticalStrut(38));

        card.add(userLabel);
        card.add(Box.createVerticalStrut(9));
        card.add(usernameField);

        card.add(Box.createVerticalStrut(24));

        card.add(passwordLabel);
        card.add(Box.createVerticalStrut(9));
        card.add(passwordField);

        card.add(Box.createVerticalStrut(10));
        card.add(showPassword);

        card.add(Box.createVerticalStrut(27));
        card.add(loginButton);

        card.add(Box.createVerticalStrut(28));
        card.add(securityNote);

        usernameField.addActionListener(e -> passwordField.requestFocus());
        passwordField.addActionListener(e -> loginUser());

        return card;
    }

    // FIELD LABEL

    private JLabel createFieldLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Monospaced", Font.BOLD, 11));
        label.setForeground(GOLD);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // INPUT FIELD STYLE

    private void styleInput(JTextField field) {

        field.setFont(new Font("SansSerif", Font.PLAIN, 15));
        field.setForeground(WHITE);
        field.setBackground(new Color(11, 19, 32));
        field.setCaretColor(GOLD);

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(57, 78, 103), 1
                ),
                new EmptyBorder(12, 14, 12, 14)
        ));

        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 49));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // FOOTER

    private JPanel createFooter() {

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(12, 45, 20, 45));

        JLabel left = new JLabel(
                "NEXUS SOC  |  LOG ANALYSIS & INCIDENT MANAGEMENT"
        );

        left.setFont(new Font("Monospaced", Font.PLAIN, 10));
        left.setForeground(new Color(105, 124, 147));

        JLabel right = new JLabel("SECURITY • VISIBILITY • CONTROL");

        right.setFont(new Font("Monospaced", Font.PLAIN, 10));
        right.setForeground(new Color(105, 124, 147));

        footer.add(left, BorderLayout.WEST);
        footer.add(right, BorderLayout.EAST);

        return footer;
    }

    // AUTHENTICATION

    private void loginUser() {

        String username = usernameField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your username and password.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        loginButton.setEnabled(false);
        loginButton.setText("AUTHENTICATING...");

        try {

            boolean result =
                    authService.loginUser(username, password);

            if (result) {

                JOptionPane.showMessageDialog(
                        this,
                        "Authentication successful!",
                        "Access Granted",
                        JOptionPane.INFORMATION_MESSAGE
                );

                // Dashboard will be opened here in a later stage.

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password.",
                        "Access Denied",
                        JOptionPane.ERROR_MESSAGE
                );

                passwordField.setText("");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database connection error.",
                    "System Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();

        } finally {

            loginButton.setEnabled(true);
            loginButton.setText("AUTHENTICATE  →");
        }
    }

    // CUSTOM BACKGROUND

    private class GradientPanel extends JPanel {

        private double phase = 0;

        GradientPanel() {

            setBackground(new Color(7, 12, 23));

            Timer animation = new Timer(45, e -> {
                phase += 0.012;
                repaint();
            });

            animation.start();
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            int w = getWidth();
            int h = getHeight();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(7, 12, 23),
                    w, h, new Color(15, 28, 48)
            );

            g2.setPaint(gradient);
            g2.fillRect(0, 0, w, h);

            // Digital grid

            g2.setColor(new Color(50, 100, 145, 17));

            for (int x = 0; x < w; x += 40) {
                g2.drawLine(x, 0, x, h);
            }

            for (int y = 0; y < h; y += 40) {
                g2.drawLine(0, y, w, y);
            }

            // Ambient blue glow

            int glowX = (int) (w * 0.35 + Math.sin(phase) * 60);
            int glowY = (int) (h * 0.45);

            RadialGradientPaint glow = new RadialGradientPaint(
                    new Point(glowX, glowY),
                    Math.max(100, w / 3f),
                    new float[]{0f, 1f},
                    new Color[]{
                            new Color(20, 110, 180, 40),
                            new Color(20, 110, 180, 0)
                    }
            );

            g2.setPaint(glow);
            g2.fillRect(0, 0, w, h);

            // Small digital points

            g2.setColor(new Color(90, 170, 220, 65));

            for (int i = 0; i < 45; i++) {

                int x = (i * 137) % Math.max(w, 1);
                int y = (i * 83) % Math.max(h, 1);

                g2.fillOval(x, y, 2, 2);
            }

            g2.dispose();
        }
    }

    // CUSTOM GLASS-STYLE CARD

    private static class RoundedPanel extends JPanel {

        private final int radius;

        RoundedPanel(int radius) {

            this.radius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            g2.setColor(new Color(0, 0, 0, 70));

            g2.fillRoundRect(
                    5, 7, w - 10, h - 10, radius, radius
            );

            g2.setColor(getBackground());

            g2.fillRoundRect(
                    0, 0, w - 10, h - 10, radius, radius
            );

            GradientPaint border = new GradientPaint(
                    0, 0, new Color(75, 143, 188, 150),
                    w, h, new Color(210, 175, 105, 130)
            );

            g2.setPaint(border);

            g2.setStroke(new BasicStroke(1.3f));

            g2.drawRoundRect(
                    0, 0, w - 10, h - 10, radius, radius
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // CUSTOM GLOWING BUTTON

    private class GlowButton extends JButton {

        private boolean hover = false;

        GlowButton(String text) {

            super(text);

            setFont(new Font("SansSerif", Font.BOLD, 14));
            setForeground(new Color(9, 16, 27));
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {

                @Override
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            if (hover && isEnabled()) {

                g2.setColor(new Color(221, 184, 105, 45));

                g2.fillRoundRect(
                        -3, -3, w + 6, h + 6, 18, 18
                );
            }

            GradientPaint paint = new GradientPaint(
                    0, 0,
                    hover ? new Color(255, 220, 145) : GOLD,
                    w, h,
                    hover ? new Color(230, 190, 110) :
                            new Color(180, 142, 76)
            );

            g2.setPaint(paint);

            g2.fillRoundRect(
                    0, 0, w, h, 14, 14
            );

            if (!isEnabled()) {
                g2.setColor(new Color(20, 25, 35, 100));
                g2.fillRoundRect(0, 0, w, h, 14, 14);
            }

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // CUSTOM SECURITY SHIELD VISUAL

    private class ShieldVisual extends JPanel {

        ShieldVisual() {

            setOpaque(false);
            setPreferredSize(new Dimension(280, 220));
            setMaximumSize(new Dimension(350, 220));
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int cx = getWidth() / 2;
            int cy = getHeight() / 2;

            // Outer rings

            g2.setStroke(new BasicStroke(1.2f));

            for (int i = 0; i < 4; i++) {

                int size = 115 + i * 23;

                g2.setColor(new Color(70, 165, 220, 35));

                g2.drawOval(
                        cx - size / 2,
                        cy - size / 2,
                        size,
                        size
                );
            }

            // Shield shape

            Path2D shield = new Path2D.Double();

            shield.moveTo(cx, cy - 67);
            shield.lineTo(cx + 55, cy - 42);
            shield.lineTo(cx + 46, cy + 27);
            shield.lineTo(cx, cy + 67);
            shield.lineTo(cx - 46, cy + 27);
            shield.lineTo(cx - 55, cy - 42);
            shield.closePath();

            GradientPaint shieldPaint = new GradientPaint(
                    cx - 50, cy - 60, new Color(31, 95, 137),
                    cx + 50, cy + 60, new Color(12, 25, 44)
            );

            g2.setPaint(shieldPaint);
            g2.fill(shield);

            g2.setColor(GOLD);
            g2.setStroke(new BasicStroke(2.2f));
            g2.draw(shield);

            // Inner security symbol

            g2.setColor(GOLD);
            g2.setStroke(new BasicStroke(
                    4f,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
            ));

            g2.drawLine(cx - 22, cy, cx - 5, cy + 18);
            g2.drawLine(cx - 5, cy + 18, cx + 27, cy - 22);

            // Center light

            g2.setColor(BLUE);
            g2.fillOval(cx - 4, cy - 4, 8, 8);

            g2.dispose();
        }
    }
}