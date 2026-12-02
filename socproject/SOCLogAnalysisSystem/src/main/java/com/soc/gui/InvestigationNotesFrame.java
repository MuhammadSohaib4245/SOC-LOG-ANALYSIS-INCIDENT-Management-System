package com.soc.gui;

import com.soc.dao.InvestigationNoteDAO;
import com.soc.model.InvestigationNote;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class InvestigationNotesFrame extends JFrame {

    private final InvestigationNoteDAO noteDAO =
            new InvestigationNoteDAO();

    private JTable table;
    private DefaultTableModel model;

    private JTextField incidentIdField;
    private JTextField userIdField;
    private JTextArea noteArea;

    public InvestigationNotesFrame() {

        setTitle("SOC - Investigation Notes");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        add(createHeader(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createFormPanel(), BorderLayout.EAST);

        loadNotes();
    }

    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(25, 35, 52));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Investigation Notes");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel subtitle = new JLabel(
                "Record and manage incident investigation findings"
        );
        subtitle.setForeground(new Color(190, 205, 220));

        JButton refresh = new JButton("Refresh");
        refresh.addActionListener(e -> loadNotes());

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

        JLabel heading = new JLabel("Investigation Records");
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        model = new DefaultTableModel(
                new String[]{
                        "Note ID", "Incident ID",
                        "User ID", "Note", "Created At"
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

        JLabel heading = new JLabel("Note Details");
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        incidentIdField = createField(panel, "Incident ID");
        userIdField = createField(panel, "User ID (optional)");

        JLabel noteLabel = new JLabel("Investigation Note");
        noteLabel.setFont(new Font("Arial", Font.BOLD, 12));

        noteArea = new JTextArea(8, 20);
        noteArea.setLineWrap(true);
        noteArea.setWrapStyleWord(true);

        JScrollPane noteScroll = new JScrollPane(noteArea);

        JButton addButton = new JButton("Add Note");
        JButton updateButton = new JButton("Update Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear Fields");

        addButton.addActionListener(e -> addNote());
        updateButton.addActionListener(e -> updateNote());
        deleteButton.addActionListener(e -> deleteNote());
        clearButton.addActionListener(e -> clearFields());

        panel.add(heading);
        panel.add(Box.createVerticalStrut(20));
        panel.add(noteLabel);
        panel.add(noteScroll);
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

    private void loadNotes() {

        try {

            model.setRowCount(0);

            List<InvestigationNote> notes =
                    noteDAO.getAllInvestigationNotes();

            for (InvestigationNote note : notes) {

                model.addRow(new Object[]{
                        note.getNoteId(),
                        note.getIncidentId(),
                        note.getUserId(),
                        note.getNote(),
                        note.getCreatedAt()
                });
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void addNote() {

        try {

            String incidentText = incidentIdField.getText().trim();
            String noteText = noteArea.getText().trim();

            if (incidentText.isEmpty() || noteText.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Incident ID and note are required."
                );
                return;
            }

            String userText = userIdField.getText().trim();

            Integer userId = userText.isEmpty()
                    ? null : Integer.parseInt(userText);

            InvestigationNote note = new InvestigationNote(
                    0,
                    Integer.parseInt(incidentText),
                    userId,
                    noteText,
                    LocalDateTime.now()
            );

            if (noteDAO.addInvestigationNote(note)) {
                JOptionPane.showMessageDialog(
                        this, "Investigation note added successfully."
                );
                clearFields();
                loadNotes();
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

            InvestigationNote note =
                    noteDAO.getInvestigationNoteById(id);

            if (note == null) return;

            incidentIdField.setText(
                    String.valueOf(note.getIncidentId())
            );

            userIdField.setText(
                    note.getUserId() == null
                            ? "" : note.getUserId().toString()
            );

            noteArea.setText(note.getNote());

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void updateNote() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                    this, "Select a note first."
            );
            return;
        }

        try {

            int id = (int) model.getValueAt(row, 0);

            InvestigationNote old =
                    noteDAO.getInvestigationNoteById(id);

            if (old == null) return;

            String incidentText = incidentIdField.getText().trim();
            String userText = userIdField.getText().trim();
            String noteText = noteArea.getText().trim();

            if (incidentText.isEmpty() || noteText.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Incident ID and note are required."
                );
                return;
            }

            Integer userId = userText.isEmpty()
                    ? null : Integer.parseInt(userText);

            InvestigationNote note = new InvestigationNote(
                    id,
                    Integer.parseInt(incidentText),
                    userId,
                    noteText,
                    old.getCreatedAt()
            );

            if (noteDAO.updateInvestigationNote(note)) {
                JOptionPane.showMessageDialog(
                        this, "Note updated successfully."
                );
                clearFields();
                loadNotes();
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    private void deleteNote() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                    this, "Select a note first."
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Delete this investigation note?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) return;

        try {

            int id = (int) model.getValueAt(row, 0);

            if (noteDAO.deleteInvestigationNote(id)) {
                JOptionPane.showMessageDialog(
                        this, "Note deleted successfully."
                );
                clearFields();
                loadNotes();
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void clearFields() {

        incidentIdField.setText("");
        userIdField.setText("");
        noteArea.setText("");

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