package com.soc.gui;

import com.soc.dao.IncidentDAO;
import com.soc.model.Incident;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class IncidentManagementFrame extends JFrame {

    private final IncidentDAO incidentDAO = new IncidentDAO();

    private JTable table;
    private DefaultTableModel model;

    private JTextField alertIdField;
    private JTextField titleField;
    private JTextField priorityField;
    private JTextField assignedToField;
    private JTextArea descriptionArea;
    private JComboBox<String> statusBox;

    public IncidentManagementFrame() {

        setTitle("SOC - Incident Management");
        setSize(1150, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        add(createHeader(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createFormPanel(), BorderLayout.EAST);

        loadIncidents();
    }

    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(25, 35, 52));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Incident Management");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel subtitle = new JLabel(
                "Track, assign and manage security incidents"
        );
        subtitle.setForeground(new Color(190, 205, 220));

        JButton refresh = new JButton("Refresh");
        refresh.addActionListener(e -> loadIncidents());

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
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 10));

        JLabel heading = new JLabel("Security Incidents");
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        model = new DefaultTableModel(
                new String[]{
                        "ID", "Alert ID", "Title",
                        "Priority", "Status", "Assigned To"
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
        panel.setPreferredSize(new Dimension(310, 0));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel heading = new JLabel("Incident Details");
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        alertIdField = createField(panel, "Alert ID");
        titleField = createField(panel, "Incident Title");
        priorityField = createField(panel, "Priority");
        assignedToField = createField(panel, "Assigned User ID (optional)");

        JLabel statusLabel = new JLabel("Status");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 12));

        statusBox = new JComboBox<>(
                new String[]{"Open", "In Progress", "Resolved", "Closed"}
        );

        JLabel descriptionLabel = new JLabel("Description");
        descriptionLabel.setFont(new Font("Arial", Font.BOLD, 12));

        descriptionArea = new JTextArea(4, 15);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        JButton addButton = new JButton("Create Incident");
        JButton updateButton = new JButton("Update Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear Fields");

        addButton.addActionListener(e -> addIncident());
        updateButton.addActionListener(e -> updateIncident());
        deleteButton.addActionListener(e -> deleteIncident());
        clearButton.addActionListener(e -> clearFields());

        panel.add(heading);
        panel.add(Box.createVerticalStrut(20));
        panel.add(statusLabel);
        panel.add(statusBox);
        panel.add(Box.createVerticalStrut(15));
        panel.add(descriptionLabel);
        panel.add(new JScrollPane(descriptionArea));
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

    private void loadIncidents() {

        try {

            model.setRowCount(0);

            List<Incident> incidents = incidentDAO.getAllIncidents();

            for (Incident incident : incidents) {

                model.addRow(new Object[]{
                        incident.getIncidentId(),
                        incident.getAlertId(),
                        incident.getIncidentTitle(),
                        incident.getPriority(),
                        incident.getStatus(),
                        incident.getAssignedTo()
                });
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void addIncident() {

        try {

            String alertText = alertIdField.getText().trim();

            if (alertText.isEmpty() || titleField.getText().trim().isEmpty()
                    || priorityField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Alert ID, title and priority are required."
                );
                return;
            }

            String assignedText = assignedToField.getText().trim();

            Integer assignedTo = assignedText.isEmpty()
                    ? null : Integer.parseInt(assignedText);

            Incident incident = new Incident(
                    0,
                    Integer.parseInt(alertText),
                    titleField.getText().trim(),
                    priorityField.getText().trim(),
                    statusBox.getSelectedItem().toString(),
                    assignedTo,
                    descriptionArea.getText().trim(),
                    LocalDateTime.now(),
                    null
            );

            if (incidentDAO.addIncident(incident)) {
                JOptionPane.showMessageDialog(this, "Incident created successfully.");
                clearFields();
                loadIncidents();
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    private void fillFields() {

        int row = table.getSelectedRow();

        if (row == -1) return;

        try {

            int id = (int) model.getValueAt(row, 0);
            Incident incident = incidentDAO.getIncidentById(id);

            if (incident == null) return;

            alertIdField.setText(
                    incident.getAlertId() == null
                            ? "" : incident.getAlertId().toString()
            );

            titleField.setText(incident.getIncidentTitle());
            priorityField.setText(incident.getPriority());

            assignedToField.setText(
                    incident.getAssignedTo() == null
                            ? "" : incident.getAssignedTo().toString()
            );

            descriptionArea.setText(incident.getIncidentDescription());
            statusBox.setSelectedItem(incident.getStatus());

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void updateIncident() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an incident first.");
            return;
        }

        try {

            int id = (int) model.getValueAt(row, 0);

            Incident old = incidentDAO.getIncidentById(id);

            if (old == null) return;

            String assignedText = assignedToField.getText().trim();

            Integer assignedTo = assignedText.isEmpty()
                    ? null : Integer.parseInt(assignedText);

            String alertText = alertIdField.getText().trim();

            Incident incident = new Incident(
                    id,
                    alertText.isEmpty() ? null : Integer.parseInt(alertText),
                    titleField.getText().trim(),
                    priorityField.getText().trim(),
                    statusBox.getSelectedItem().toString(),
                    assignedTo,
                    descriptionArea.getText().trim(),
                    old.getCreatedAt(),
                    statusBox.getSelectedItem().toString().equals("Resolved")
                            ? LocalDateTime.now() : old.getResolvedAt()
            );

            if (incidentDAO.updateIncident(incident)) {
                JOptionPane.showMessageDialog(this, "Incident updated successfully.");
                clearFields();
                loadIncidents();
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    private void deleteIncident() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an incident first.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Delete this incident?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) return;

        try {

            int id = (int) model.getValueAt(row, 0);

            if (incidentDAO.deleteIncident(id)) {
                JOptionPane.showMessageDialog(this, "Incident deleted.");
                clearFields();
                loadIncidents();
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void clearFields() {

        alertIdField.setText("");
        titleField.setText("");
        priorityField.setText("");
        assignedToField.setText("");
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