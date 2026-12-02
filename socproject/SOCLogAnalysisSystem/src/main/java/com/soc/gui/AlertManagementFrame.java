package com.soc.gui;

import com.soc.dao.AlertDAO;
import com.soc.model.Alert;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class AlertManagementFrame extends JFrame {

    private final AlertDAO alertDAO = new AlertDAO();

    private JTable table;
    private DefaultTableModel model;

    private JTextField titleField;
    private JTextField severityField;
    private JTextField logIdField;
    private JTextArea descriptionArea;
    private JComboBox<String> statusBox;

    public AlertManagementFrame() {

        setTitle("SOC - Alert Management");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        add(createHeader(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createFormPanel(), BorderLayout.EAST);

        loadAlerts();
    }

    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(25, 35, 52));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Alert Management");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel subtitle = new JLabel("Monitor and manage detected security alerts");
        subtitle.setForeground(new Color(190, 205, 220));

        JButton refresh = new JButton("Refresh");
        refresh.addActionListener(e -> loadAlerts());

        JPanel labels = new JPanel();
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));
        labels.setBackground(new Color(25, 35, 52));
        labels.add(title);
        labels.add(Box.createVerticalStrut(5));
        labels.add(subtitle);

        panel.add(labels, BorderLayout.WEST);
        panel.add(refresh, BorderLayout.EAST);

        return panel;
    }

    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new javax.swing.border.EmptyBorder(20, 20, 20, 10));

        JLabel heading = new JLabel("Detected Alerts");
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        model = new DefaultTableModel(
                new String[]{
                        "Alert ID", "Log ID", "Title",
                        "Severity", "Status", "Created At"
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

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFields();
            }
        });

        panel.add(heading, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }

    private JPanel createFormPanel() {

        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(300, 0));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel heading = new JLabel("Alert Details");
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        logIdField = createField(panel, "Security Log ID");
        titleField = createField(panel, "Alert Title");
        severityField = createField(panel, "Severity");

        JLabel statusLabel = new JLabel("Status");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 12));

        statusBox = new JComboBox<>(
                new String[]{"New", "In Progress", "Resolved", "Closed"}
        );

        JLabel descriptionLabel = new JLabel("Description");
        descriptionLabel.setFont(new Font("Arial", Font.BOLD, 12));

        descriptionArea = new JTextArea(4, 15);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        JButton updateButton = new JButton("Update Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear Fields");

        updateButton.addActionListener(e -> updateAlert());
        deleteButton.addActionListener(e -> deleteAlert());
        clearButton.addActionListener(e -> clearFields());

        panel.add(heading);
        panel.add(Box.createVerticalStrut(20));
        panel.add(statusLabel);
        panel.add(statusBox);
        panel.add(Box.createVerticalStrut(15));
        panel.add(descriptionLabel);
        panel.add(new JScrollPane(descriptionArea));
        panel.add(Box.createVerticalStrut(20));
        panel.add(updateButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(deleteButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(clearButton);

        return panel;
    }

    private JTextField createField(JPanel panel, String name) {

        JLabel label = new JLabel(name);
        label.setFont(new Font("Arial", Font.BOLD, 12));

        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(field);
        panel.add(Box.createVerticalStrut(12));

        return field;
    }

    private void loadAlerts() {

        try {

            model.setRowCount(0);

            List<Alert> alerts = alertDAO.getAllAlerts();

            for (Alert alert : alerts) {

                model.addRow(new Object[]{
                        alert.getAlertId(),
                        alert.getLogId(),
                        alert.getAlertTitle(),
                        alert.getSeverity(),
                        alert.getStatus(),
                        alert.getCreatedAt()
                });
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
            Alert alert = alertDAO.getAlertById(id);

            if (alert == null) return;

            logIdField.setText(String.valueOf(alert.getLogId()));
            titleField.setText(alert.getAlertTitle());
            severityField.setText(alert.getSeverity());
            descriptionArea.setText(alert.getAlertDescription());
            statusBox.setSelectedItem(alert.getStatus());

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void updateAlert() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an alert first.");
            return;
        }

        try {

            int alertId = (int) model.getValueAt(row, 0);

            Alert alert = new Alert(
                    alertId,
                    Integer.parseInt(logIdField.getText().trim()),
                    titleField.getText().trim(),
                    severityField.getText().trim(),
                    descriptionArea.getText().trim(),
                    statusBox.getSelectedItem().toString(),
                    alertDAO.getAlertById(alertId).getCreatedAt()
            );

            if (alertDAO.updateAlert(alert)) {
                JOptionPane.showMessageDialog(this, "Alert updated successfully.");
                clearFields();
                loadAlerts();
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    private void deleteAlert() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an alert first.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Delete this alert?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) return;

        try {

            int id = (int) model.getValueAt(row, 0);

            if (alertDAO.deleteAlert(id)) {
                JOptionPane.showMessageDialog(this, "Alert deleted.");
                clearFields();
                loadAlerts();
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void clearFields() {

        logIdField.setText("");
        titleField.setText("");
        severityField.setText("");
        descriptionArea.setText("");
        statusBox.setSelectedIndex(0);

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