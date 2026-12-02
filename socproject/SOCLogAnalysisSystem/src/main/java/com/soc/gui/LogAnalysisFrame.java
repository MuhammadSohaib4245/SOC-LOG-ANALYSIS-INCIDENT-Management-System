package com.soc.gui;

import com.soc.service.LogAnalysisService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class LogAnalysisFrame extends JFrame {

    private final LogAnalysisService analysisService =
            new LogAnalysisService();

    private static final Color NAVY = new Color(19, 32, 57);
    private static final Color BACKGROUND = new Color(240, 244, 249);
    private static final Color WHITE = Color.WHITE;
    private static final Color GOLD = new Color(232, 177, 55);
    private static final Color TEXT = new Color(35, 48, 68);
    private static final Color MUTED = new Color(115, 128, 145);

    private JLabel statusValue;
    private JLabel resultValue;
    private JTextArea activityArea;
    private JButton analyzeButton;

    public LogAnalysisFrame() {

        setTitle("SOC Log Analysis - Log Analysis");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(800, 600));

        buildInterface();
    }

    private void buildInterface() {

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BACKGROUND);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(24, 30, 24, 30));

        JLabel title = new JLabel("LOG ANALYSIS ENGINE");
        title.setFont(new Font("Segoe UI", Font.BOLD, 23));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
                "Automated Security Log Monitoring & Threat Detection"
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(185, 199, 220));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(7));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        // CONTENT
        JPanel content = new JPanel();
        content.setBackground(BACKGROUND);
        content.setBorder(new EmptyBorder(30, 30, 30, 30));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel overview = new JLabel("ANALYSIS OVERVIEW");
        overview.setFont(new Font("Segoe UI", Font.BOLD, 16));
        overview.setForeground(TEXT);

        content.add(overview);
        content.add(Box.createVerticalStrut(18));

        // STATUS CARD
        JPanel statusCard = createCard();

        JLabel statusTitle = new JLabel("ENGINE STATUS");
        statusTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusTitle.setForeground(MUTED);

        statusValue = new JLabel("READY");
        statusValue.setFont(new Font("Segoe UI", Font.BOLD, 25));
        statusValue.setForeground(new Color(65, 160, 110));

        statusCard.add(statusTitle);
        statusCard.add(Box.createVerticalStrut(12));
        statusCard.add(statusValue);

        // RESULT CARD
        JPanel resultCard = createCard();

        JLabel resultTitle = new JLabel("ALERTS GENERATED");
        resultTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        resultTitle.setForeground(MUTED);

        resultValue = new JLabel("0");
        resultValue.setFont(new Font("Segoe UI", Font.BOLD, 25));
        resultValue.setForeground(NAVY);

        resultCard.add(resultTitle);
        resultCard.add(Box.createVerticalStrut(12));
        resultCard.add(resultValue);

        JPanel cards = new JPanel(new GridLayout(1, 2, 18, 18));
        cards.setBackground(BACKGROUND);
        cards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 125));
        cards.add(statusCard);
        cards.add(resultCard);

        content.add(cards);
        content.add(Box.createVerticalStrut(28));

        // ANALYSIS BUTTON
        analyzeButton = new JButton("RUN LOG ANALYSIS");
        analyzeButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        analyzeButton.setBackground(GOLD);
        analyzeButton.setForeground(NAVY);
        analyzeButton.setFocusPainted(false);
        analyzeButton.setBorder(new EmptyBorder(15, 25, 15, 25));
        analyzeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        analyzeButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        analyzeButton.addActionListener(e -> runAnalysis());

        content.add(analyzeButton);
        content.add(Box.createVerticalStrut(28));

        // ACTIVITY LOG
        JLabel activityTitle = new JLabel("ANALYSIS ACTIVITY");
        activityTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        activityTitle.setForeground(TEXT);

        content.add(activityTitle);
        content.add(Box.createVerticalStrut(12));

        activityArea = new JTextArea(12, 50);
        activityArea.setEditable(false);
        activityArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        activityArea.setForeground(TEXT);
        activityArea.setBackground(WHITE);
        activityArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        activityArea.setText(
                "SOC LOG ANALYSIS ENGINE\n" +
                        "----------------------------------------\n" +
                        "Engine initialized successfully.\n" +
                        "Waiting for analysis command...\n"
        );

        JScrollPane activityScroll = new JScrollPane(activityArea);
        activityScroll.setBorder(BorderFactory.createLineBorder(
                new Color(220, 226, 234)
        ));
        activityScroll.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 260)
        );

        content.add(activityScroll);

        JLabel footer = new JLabel(
                "Educational keyword-based detection. Alerts require investigation."
        );
        footer.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        footer.setForeground(MUTED);

        content.add(Box.createVerticalStrut(15));
        content.add(footer);

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(BACKGROUND);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        main.add(header, BorderLayout.NORTH);
        main.add(scrollPane, BorderLayout.CENTER);

        add(main);
    }

    private JPanel createCard() {

        JPanel panel = new JPanel();
        panel.setBackground(WHITE);
        panel.setBorder(new EmptyBorder(20, 22, 20, 22));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        return panel;
    }

    private void runAnalysis() {

        analyzeButton.setEnabled(false);
        statusValue.setText("ANALYZING...");
        statusValue.setForeground(GOLD);

        activityArea.append("\nStarting log analysis...\n");
        activityArea.append("Reading security logs from database...\n");

        try {
            int generated = analysisService.analyzeLogs();

            resultValue.setText(String.valueOf(generated));
            statusValue.setText("COMPLETED");
            statusValue.setForeground(new Color(65, 160, 110));

            activityArea.append(
                    "Analysis completed successfully.\n"
            );

            activityArea.append(
                    "New alerts generated: " + generated + "\n"
            );

            activityArea.append(
                    "Existing alerts were not duplicated.\n"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Analysis completed!\nNew alerts generated: " + generated,
                    "Analysis Result",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (SQLException ex) {

            statusValue.setText("ERROR");
            statusValue.setForeground(Color.RED);

            activityArea.append(
                    "Database error: " + ex.getMessage() + "\n"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Analysis failed:\n" + ex.getMessage(),
                    "Analysis Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {
            analyzeButton.setEnabled(true);
        }
    }
}