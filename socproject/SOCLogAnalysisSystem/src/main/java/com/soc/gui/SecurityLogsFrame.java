package com.soc.gui;

import com.soc.dao.SecurityLogDAO;
import com.soc.model.SecurityLog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class SecurityLogsFrame extends JFrame {

    private final SecurityLogDAO logDAO = new SecurityLogDAO();

    private JTable table;
    private DefaultTableModel model;

    private JTextField eventField;
    private JTextField usernameField;
    private JTextField ipField;
    private JTextField sourceField;
    private JTextField timeField;
    private JTextArea descriptionArea;

    public SecurityLogsFrame() {

        setTitle("SOC System - Security Logs");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        getContentPane().setBackground(new Color(242, 245, 249));

        add(createHeader(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createFormPanel(), BorderLayout.EAST);

        loadLogs();
    }

    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(25, 35, 52));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Security Log Management");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel subtitle = new JLabel("View and manage security events");
        subtitle.setForeground(new Color(190, 205, 220));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel text = new JPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.setBackground(new Color(25, 35, 52));

        text.add(title);
        text.add(Box.createVerticalStrut(5));
        text.add(subtitle);

        JButton refresh = new JButton("Refresh");
        refresh.addActionListener(e -> loadLogs());

        panel.add(text, BorderLayout.WEST);
        panel.add(refresh, BorderLayout.EAST);

        return panel;
    }

    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 10));

        JLabel heading = new JLabel("Security Events");
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        model = new DefaultTableModel(
                new String[]{
                        "ID", "Event Type", "Username",
                        "Source IP", "Source", "Date & Time"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        JScrollPane scrollPane = new JScrollPane(table);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createFormPanel() {

        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(300, 0));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel heading = new JLabel("Log Details");
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        eventField = createField(panel, "Event Type");
        usernameField = createField(panel, "Username");
        ipField = createField(panel, "Source IP");
        sourceField = createField(panel, "Source Type");
        timeField = createField(panel, "Date & Time");

        JLabel descriptionLabel = new JLabel("Description");
        descriptionLabel.setFont(new Font("Arial", Font.BOLD, 12));

        descriptionArea = new JTextArea(4, 15);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        JScrollPane descriptionScroll = new JScrollPane(descriptionArea);

        JButton addButton = new JButton("Add Log");
        JButton updateButton = new JButton("Update Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear Fields");

        addButton.addActionListener(e -> addLog());
        updateButton.addActionListener(e -> updateLog());
        deleteButton.addActionListener(e -> deleteLog());
        clearButton.addActionListener(e -> clearFields());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFields();
            }
        });

        panel.add(heading);
        panel.add(Box.createVerticalStrut(20));
        panel.add(descriptionLabel);
        panel.add(descriptionScroll);
        panel.add(Box.createVerticalStrut(15));

        panel.add(addButton);
        panel.add(Box.createVerticalStrut(8));
        panel.add(updateButton);
        panel.add(Box.createVerticalStrut(8));
        panel.add(deleteButton);
        panel.add(Box.createVerticalStrut(8));
        panel.add(clearButton);

        return panel;
    }

    private JTextField createField(JPanel panel, String label) {

        JLabel heading = new JLabel(label);
        heading.setFont(new Font("Arial", Font.BOLD, 12));

        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));

        panel.add(heading);
        panel.add(Box.createVerticalStrut(5));
        panel.add(field);
        panel.add(Box.createVerticalStrut(12));

        return field;
    }

    private void loadLogs() {

        try {

            model.setRowCount(0);

            List<SecurityLog> logs = logDAO.getAllSecurityLogs();

            for (SecurityLog log : logs) {

                model.addRow(new Object[]{
                        log.getLogId(),
                        log.getEventType(),
                        log.getUsername(),
                        log.getSourceIp(),
                        log.getSourceType(),
                        log.getLogTime()
                });
            }

        } catch (SQLException e) {

            showError(e);
        }
    }

    private void addLog() {

        try {

            SecurityLog log = new SecurityLog(
                    0,
                    eventField.getText().trim(),
                    usernameField.getText().trim(),
                    ipField.getText().trim(),
                    descriptionArea.getText().trim(),
                    sourceField.getText().trim(),
                    LocalDateTime.parse(timeField.getText().trim())
            );

            if (log.getEventType().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter event type.");
                return;
            }

            if (logDAO.addSecurityLog(log)) {
                JOptionPane.showMessageDialog(this, "Log added successfully.");
                clearFields();
                loadLogs();
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    private void updateLog() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a log first.");
            return;
        }

        try {

            int id = (int) model.getValueAt(row, 0);

            SecurityLog log = new SecurityLog(
                    id,
                    eventField.getText().trim(),
                    usernameField.getText().trim(),
                    ipField.getText().trim(),
                    descriptionArea.getText().trim(),
                    sourceField.getText().trim(),
                    LocalDateTime.parse(timeField.getText().trim())
            );

            if (logDAO.updateSecurityLog(log)) {
                JOptionPane.showMessageDialog(this, "Log updated.");
                clearFields();
                loadLogs();
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    private void deleteLog() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a log first.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this log?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) return;

        try {

            int id = (int) model.getValueAt(row, 0);

            if (logDAO.deleteSecurityLog(id)) {
                JOptionPane.showMessageDialog(this, "Log deleted.");
                clearFields();
                loadLogs();
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void fillFields() {

        int row = table.getSelectedRow();

        if (row == -1) return;

        try {

            int id = (int) model.getValueAt(row, 0);
            SecurityLog log = logDAO.getSecurityLogById(id);

            if (log == null) return;

            eventField.setText(log.getEventType());
            usernameField.setText(log.getUsername());
            ipField.setText(log.getSourceIp());
            sourceField.setText(log.getSourceType());
            descriptionArea.setText(log.getDescription());
            timeField.setText(log.getLogTime().toString());

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void clearFields() {

        eventField.setText("");
        usernameField.setText("");
        ipField.setText("");
        sourceField.setText("");
        timeField.setText("");
        descriptionArea.setText("");

        table.clearSelection();
    }

    private void showError(Exception e) {

        JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}