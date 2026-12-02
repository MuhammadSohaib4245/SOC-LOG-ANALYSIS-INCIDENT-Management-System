package com.soc.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.soc.config.DBConnection;
import com.soc.model.InvestigationNote;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InvestigationNoteDAO {
    public boolean addInvestigationNote(InvestigationNote note) throws SQLException {

        String sql = "INSERT INTO investigation_notes (incident_id, user_id, note) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, note.getIncidentId());

            if (note.getUserId() == null) {
                statement.setNull(2, java.sql.Types.INTEGER);
            } else {
                statement.setInt(2, note.getUserId());
            }

            statement.setString(3, note.getNote());

            return statement.executeUpdate() > 0;
        }
    }
    public List<InvestigationNote> getAllInvestigationNotes() throws SQLException {

        List<InvestigationNote> notes = new ArrayList<>();

        String sql = "SELECT * FROM investigation_notes";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                InvestigationNote note = new InvestigationNote(
                        resultSet.getInt("note_id"),
                        resultSet.getInt("incident_id"),
                        (Integer) resultSet.getObject("user_id"),
                        resultSet.getString("note"),
                        resultSet.getTimestamp("created_at").toLocalDateTime()
                );

                notes.add(note);
            }
        }

        return notes;
    }public InvestigationNote getInvestigationNoteById(int noteId) throws SQLException {

        String sql = "SELECT * FROM investigation_notes WHERE note_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, noteId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    return new InvestigationNote(
                            resultSet.getInt("note_id"),
                            resultSet.getInt("incident_id"),
                            (Integer) resultSet.getObject("user_id"),
                            resultSet.getString("note"),
                            resultSet.getTimestamp("created_at").toLocalDateTime()
                    );
                }
            }
        }

        return null;
    }public boolean updateInvestigationNote(InvestigationNote note) throws SQLException {

        String sql = "UPDATE investigation_notes SET incident_id = ?, user_id = ?, note = ? WHERE note_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, note.getIncidentId());

            if (note.getUserId() == null) {
                statement.setNull(2, java.sql.Types.INTEGER);
            } else {
                statement.setInt(2, note.getUserId());
            }

            statement.setString(3, note.getNote());
            statement.setInt(4, note.getNoteId());

            return statement.executeUpdate() > 0;
        }
    }public boolean deleteInvestigationNote(int noteId) throws SQLException {

        String sql = "DELETE FROM investigation_notes WHERE note_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, noteId);

            return statement.executeUpdate() > 0;
        }
    }
}