package com.soc.gui;

import com.soc.dao.DashboardDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class ReportsFrame extends JFrame {

    private final DashboardDAO dashboardDAO = new DashboardDAO();

    private static final Color BACKGROUND = new Color(240, 244, 249);
    private static final Color NAVY = new Color(19, 32, 57);
    private static final Color CARD = Color.WHITE;
    private static final Color GOLD = new Color(232, 177, 55);
    private static final Color CYAN = new Color(30, 160, 190);
    private static final Color TEXT = new Color(35, 48, 68);
    private static final Color MUTED = new Color(115, 128, 145);

    private JLabel logsValue;
    private JLabel alertsValue;
    private JLabel openValue;
    private JLabel resolvedValue;

    private JLabel criticalValue;
    private JLabel highValue;
    private JLabel mediumValue;
    private JLabel lowValue;

    private JProgressBar criticalBar;
    private JProgressBar highBar;
    private JProgressBar mediumBar;
    private JProgressBar lowBar;

    public ReportsFrame() {
        setTitle("SOC Log Analysis - Reports & Statistics");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(850, 600));

        buildInterface();
        loadReports();
    }

    private void buildInterface() {

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BACKGROUND);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(22, 28, 22, 28));

        JLabel heading = new JLabel("REPORTS & STATISTICS");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 23));

        JLabel subtitle = new JLabel("Security Operations Center | System Overview");
        subtitle.setForeground(new Color(185, 199, 220));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JPanel headingPanel = new JPanel();
        headingPanel.setOpaque(false);
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(6));
        headingPanel.add(subtitle);

        JButton refreshButton = new JButton("Refresh Reports");
        refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        refreshButton.setBackground(GOLD);
        refreshButton.setForeground(NAVY);
        refreshButton.setFocusPainted(false);
        refreshButton.setBorder(new EmptyBorder(11, 18, 11, 18));
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.addActionListener(e -> loadReports());

        header.add(headingPanel, BorderLayout.WEST);
        header.add(refreshButton, BorderLayout.EAST);

        // CONTENT
        JPanel content = new JPanel();
        content.setBackground(BACKGROUND);
        content.setBorder(new EmptyBorder(25, 28, 25, 28));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel overviewTitle = createSectionTitle("SYSTEM OVERVIEW");
        content.add(overviewTitle);
        content.add(Box.createVerticalStrut(15));

        // STATISTICS CARDS
        JPanel cards = new JPanel(new GridLayout(1, 4, 15, 15));
        cards.setBackground(BACKGROUND);
        cards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 125));

        logsValue = new JLabel("0");
        alertsValue = new JLabel("0");
        openValue = new JLabel("0");
        resolvedValue = new JLabel("0");

        cards.add(createCard("TOTAL SECURITY LOGS", logsValue, CYAN));
        cards.add(createCard("TOTAL ALERTS", alertsValue, GOLD));
        cards.add(createCard("OPEN INCIDENTS", openValue, new Color(220, 100, 80)));
        cards.add(createCard("RESOLVED INCIDENTS", resolvedValue, new Color(65, 160, 110)));

        content.add(cards);
        content.add(Box.createVerticalStrut(30));

        // SEVERITY SECTION
        JLabel severityTitle = createSectionTitle("ALERTS BY SEVERITY");
        content.add(severityTitle);
        content.add(Box.createVerticalStrut(15));

        JPanel severityPanel = new JPanel();
        severityPanel.setBackground(CARD);
        severityPanel.setBorder(new EmptyBorder(22, 25, 22, 25));
        severityPanel.setLayout(new BoxLayout(severityPanel, BoxLayout.Y_AXIS));
        severityPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));

        criticalValue = new JLabel("0");
        highValue = new JLabel("0");
        mediumValue = new JLabel("0");
        lowValue = new JLabel("0");

        criticalBar = createProgressBar(new Color(210, 65, 65));
        highBar = createProgressBar(new Color(230, 135, 55));
        mediumBar = createProgressBar(new Color(220, 185, 65));
        lowBar = createProgressBar(new Color(65, 160, 110));

        severityPanel.add(createSeverityRow("Critical", criticalValue, criticalBar));
        severityPanel.add(Box.createVerticalStrut(18));
        severityPanel.add(createSeverityRow("High", highValue, highBar));
        severityPanel.add(Box.createVerticalStrut(18));
        severityPanel.add(createSeverityRow("Medium", mediumValue, mediumBar));
        severityPanel.add(Box.createVerticalStrut(18));
        severityPanel.add(createSeverityRow("Low", lowValue, lowBar));

        content.add(severityPanel);
        content.add(Box.createVerticalStrut(25));

        JLabel note = new JLabel(
                "Note: Statistics are loaded directly from your SOC database."
        );
        note.setForeground(MUTED);
        note.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        content.add(note);

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(BACKGROUND);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        main.add(header, BorderLayout.NORTH);
        main.add(scrollPane, BorderLayout.CENTER);

        add(main);
    }

    private JLabel createSectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(TEXT);
        return label;
    }

    private JPanel createCard(String title, JLabel value, Color accent) {

        JPanel panel = new JPanel();
        panel.setBackground(CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
                new EmptyBorder(17, 15, 17, 15)
        ));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 10));
        titleLabel.setForeground(MUTED);

        value.setFont(new Font("Segoe UI", Font.BOLD, 29));
        value.setForeground(TEXT);

        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(13));
        panel.add(value);

        return panel;
    }

    private JProgressBar createProgressBar(Color color) {

        JProgressBar bar = new JProgressBar(0, 100);
        bar.setStringPainted(false);
        bar.setForeground(color);
        bar.setBackground(new Color(230, 235, 241));
        bar.setBorderPainted(false);
        bar.setPreferredSize(new Dimension(500, 12));
        bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 12));

        return bar;
    }

    private JPanel createSeverityRow(
            String title, JLabel value, JProgressBar bar) {

        JPanel row = new JPanel(new BorderLayout(15, 8));
        row.setBackground(CARD);

        JLabel name = new JLabel(title);
        name.setFont(new Font("Segoe UI", Font.BOLD, 13));
        name.setForeground(TEXT);

        value.setFont(new Font("Segoe UI", Font.BOLD, 13));
        value.setForeground(TEXT);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(CARD);
        top.add(name, BorderLayout.WEST);
        top.add(value, BorderLayout.EAST);

        row.add(top, BorderLayout.NORTH);
        row.add(bar, BorderLayout.CENTER);

        return row;
    }

    private void loadReports() {

        try {
            int totalLogs = dashboardDAO.getTotalLogs();
            int totalAlerts = dashboardDAO.getTotalAlerts();
            int openIncidents = dashboardDAO.getOpenIncidents();
            int resolvedIncidents = dashboardDAO.getResolvedIncidents();

            int critical = dashboardDAO.getAlertsBySeverity("Critical");
            int high = dashboardDAO.getAlertsBySeverity("High");
            int medium = dashboardDAO.getAlertsBySeverity("Medium");
            int low = dashboardDAO.getAlertsBySeverity("Low");

            logsValue.setText(String.valueOf(totalLogs));
            alertsValue.setText(String.valueOf(totalAlerts));
            openValue.setText(String.valueOf(openIncidents));
            resolvedValue.setText(String.valueOf(resolvedIncidents));

            criticalValue.setText(String.valueOf(critical));
            highValue.setText(String.valueOf(high));
            mediumValue.setText(String.valueOf(medium));
            lowValue.setText(String.valueOf(low));

            int maximum = Math.max(1,
                    Math.max(Math.max(critical, high),
                            Math.max(medium, low)));

            criticalBar.setMaximum(maximum);
            highBar.setMaximum(maximum);
            mediumBar.setMaximum(maximum);
            lowBar.setMaximum(maximum);

            criticalBar.setValue(critical);
            highBar.setValue(high);
            mediumBar.setValue(medium);
            lowBar.setValue(low);

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load reports.\n" + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}