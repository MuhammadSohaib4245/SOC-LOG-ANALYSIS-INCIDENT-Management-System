package com.soc.gui;

import com.soc.dao.DashboardDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class DashboardFrame extends JFrame {

    private final DashboardDAO dashboardDAO = new DashboardDAO();

    private JLabel logsValue;
    private JLabel alertsValue;
    private JLabel openValue;
    private JLabel resolvedValue;

    private static final Color BACKGROUND = new Color(242, 245, 249);
    private static final Color SIDEBAR = new Color(25, 35, 52);
    private static final Color BLUE = new Color(40, 105, 190);
    private static final Color WHITE = Color.WHITE;
    private static final Color TEXT = new Color(40, 50, 65);

    public DashboardFrame() {

        setTitle("SOC Log Analysis & Incident Management System");
        setSize(1200, 750);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createSidebar(), BorderLayout.WEST);
        add(createMainPanel(), BorderLayout.CENTER);

        loadStatistics();
    }

    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBackground(SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 15, 20, 15));

        JLabel title = new JLabel("SOC SYSTEM");
        title.setForeground(WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Security Operations Center");
        subtitle.setForeground(new Color(170, 185, 205));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(title);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(35));

        addNavigationButton(sidebar, "Dashboard");
        addNavigationButton(sidebar, "Security Logs");
        addNavigationButton(sidebar, "Log Analysis");
        addNavigationButton(sidebar, "Alerts");
        addNavigationButton(sidebar, "Incidents");
        addNavigationButton(sidebar, "Investigation Notes");
        addNavigationButton(sidebar, "Reports");

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("SOC Management System");
        footer.setForeground(new Color(160, 175, 195));
        footer.setFont(new Font("Arial", Font.PLAIN, 11));

        sidebar.add(footer);

        return sidebar;
    }

    private void addNavigationButton(JPanel sidebar, String name) {

        JButton button = new JButton(name);

        button.setMaximumSize(new Dimension(200, 43));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setForeground(WHITE);
        button.setBackground(SIDEBAR);
        button.setBorder(new EmptyBorder(10, 15, 10, 10));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> openModule(name));

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(5));
    }

    private void openModule(String name) {

        JFrame frame;

        switch (name) {

            case "Dashboard":
                loadStatistics();
                return;

            case "Security Logs":
                frame = new SecurityLogsFrame();
                break;

            case "Log Analysis":
                frame = new LogAnalysisFrame();
                break;

            case "Alerts":
                frame = new AlertManagementFrame();
                break;

            case "Incidents":
                frame = new IncidentManagementFrame();
                break;

            case "Investigation Notes":
                frame = new InvestigationNotesFrame();
                break;

            case "Reports":
                frame = new ReportsFrame();
                break;

            default:
                return;
        }

        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setVisible(true);
    }

    private JPanel createMainPanel() {

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BACKGROUND);
        main.setBorder(new EmptyBorder(25, 25, 25, 25));

        main.add(createHeader(), BorderLayout.NORTH);
        main.add(createDashboardContent(), BorderLayout.CENTER);

        return main;
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BACKGROUND);
        header.setBorder(new EmptyBorder(0, 0, 25, 0));

        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(TEXT);

        JLabel description = new JLabel(
                "Security monitoring and incident overview"
        );
        description.setFont(new Font("Arial", Font.PLAIN, 13));
        description.setForeground(Color.GRAY);

        JPanel titles = new JPanel();
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.setBackground(BACKGROUND);
        titles.add(heading);
        titles.add(Box.createVerticalStrut(5));
        titles.add(description);

        JButton refresh = new JButton("Refresh Data");
        refresh.setBackground(BLUE);
        refresh.setForeground(WHITE);
        refresh.setFocusPainted(false);
        refresh.setFont(new Font("Arial", Font.BOLD, 12));
        refresh.addActionListener(e -> loadStatistics());

        header.add(titles, BorderLayout.WEST);
        header.add(refresh, BorderLayout.EAST);

        return header;
    }

    private JPanel createDashboardContent() {

        JPanel content = new JPanel();
        content.setBackground(BACKGROUND);
        content.setLayout(new BorderLayout(0, 20));

        JPanel cards = new JPanel(new GridLayout(1, 4, 15, 15));
        cards.setBackground(BACKGROUND);

        cards.add(createMetricCard("TOTAL LOGS", "0", "Security events", 1));
        cards.add(createMetricCard("TOTAL ALERTS", "0", "Detected alerts", 2));
        cards.add(createMetricCard("OPEN INCIDENTS", "0", "Pending cases", 3));
        cards.add(createMetricCard("RESOLVED INCIDENTS", "0", "Completed cases", 4));

        JPanel information = new JPanel(new GridLayout(1, 2, 15, 15));
        information.setBackground(BACKGROUND);

        information.add(createInformationPanel(
                "System Overview",
                "Welcome to the SOC Log Analysis System.\n\n"
                        + "Monitor security events, identify suspicious "
                        + "activity, manage alerts and investigate incidents."
        ));

        information.add(createInformationPanel(
                "Project Modules",
                "1. User Management\n"
                        + "2. Security Log Management\n"
                        + "3. Log Analysis and Detection\n"
                        + "4. Alert Management\n"
                        + "5. Incident Management\n"
                        + "6. Investigation Records\n"
                        + "7. Reports and Statistics"
        ));

        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setBackground(BACKGROUND);
        center.add(cards, BorderLayout.NORTH);
        center.add(information, BorderLayout.CENTER);

        content.add(center, BorderLayout.NORTH);

        return content;
    }

    private JPanel createMetricCard(
            String title,
            String initialValue,
            String description,
            int type
    ) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 238)),
                new EmptyBorder(20, 18, 20, 18)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        titleLabel.setForeground(Color.GRAY);

        JLabel valueLabel = new JLabel(initialValue);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 32));
        valueLabel.setForeground(getMetricColor(type));

        JLabel descriptionLabel = new JLabel(description);
        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        descriptionLabel.setForeground(Color.GRAY);

        if (type == 1) logsValue = valueLabel;
        if (type == 2) alertsValue = valueLabel;
        if (type == 3) openValue = valueLabel;
        if (type == 4) resolvedValue = valueLabel;

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(valueLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(descriptionLabel);

        return card;
    }

    private Color getMetricColor(int type) {

        switch (type) {
            case 1:
                return BLUE;
            case 2:
                return new Color(220, 145, 35);
            case 3:
                return new Color(205, 65, 65);
            case 4:
                return new Color(40, 155, 105);
            default:
                return TEXT;
        }
    }

    private JPanel createInformationPanel(
            String title,
            String information
    ) {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 238)),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 17));
        heading.setForeground(TEXT);

        JTextArea text = new JTextArea(information);
        text.setFont(new Font("Arial", Font.PLAIN, 14));
        text.setForeground(new Color(85, 95, 110));
        text.setBackground(WHITE);
        text.setEditable(false);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(text, BorderLayout.CENTER);

        return panel;
    }

    private void loadStatistics() {

        try {

            logsValue.setText(
                    String.valueOf(dashboardDAO.getTotalLogs())
            );

            alertsValue.setText(
                    String.valueOf(dashboardDAO.getTotalAlerts())
            );

            openValue.setText(
                    String.valueOf(dashboardDAO.getOpenIncidents())
            );

            resolvedValue.setText(
                    String.valueOf(dashboardDAO.getResolvedIncidents())
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load dashboard statistics:\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}