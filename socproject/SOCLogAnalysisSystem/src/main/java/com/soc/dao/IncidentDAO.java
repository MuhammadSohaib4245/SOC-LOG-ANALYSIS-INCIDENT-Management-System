package com.soc.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.soc.config.DBConnection;
import com.soc.model.Incident;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class IncidentDAO {
    public boolean addIncident(Incident incident) throws SQLException {

        String sql = "INSERT INTO incidents (alert_id, incident_title, priority, status, assigned_to, incident_description) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            if (incident.getAlertId() == null) {
                statement.setNull(1, java.sql.Types.INTEGER);
            } else {
                statement.setInt(1, incident.getAlertId());
            }

            statement.setString(2, incident.getIncidentTitle());
            statement.setString(3, incident.getPriority());
            statement.setString(4, incident.getStatus());

            if (incident.getAssignedTo() == null) {
                statement.setNull(5, java.sql.Types.INTEGER);
            } else {
                statement.setInt(5, incident.getAssignedTo());
            }

            statement.setString(6, incident.getIncidentDescription());

            return statement.executeUpdate() > 0;
        }
    }
    public List<Incident> getAllIncidents() throws SQLException {

        List<Incident> incidents = new ArrayList<>();

        String sql = "SELECT * FROM incidents";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Incident incident = new Incident(
                        resultSet.getInt("incident_id"),
                        (Integer) resultSet.getObject("alert_id"),
                        resultSet.getString("incident_title"),
                        resultSet.getString("priority"),
                        resultSet.getString("status"),
                        (Integer) resultSet.getObject("assigned_to"),
                        resultSet.getString("incident_description"),
                        resultSet.getTimestamp("created_at").toLocalDateTime(),
                        resultSet.getTimestamp("resolved_at") == null
                                ? null
                                : resultSet.getTimestamp("resolved_at").toLocalDateTime()
                );

                incidents.add(incident);
            }
        }

        return incidents;
    }public Incident getIncidentById(int incidentId) throws SQLException {

        String sql = "SELECT * FROM incidents WHERE incident_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, incidentId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    return new Incident(
                            resultSet.getInt("incident_id"),
                            (Integer) resultSet.getObject("alert_id"),
                            resultSet.getString("incident_title"),
                            resultSet.getString("priority"),
                            resultSet.getString("status"),
                            (Integer) resultSet.getObject("assigned_to"),
                            resultSet.getString("incident_description"),
                            resultSet.getTimestamp("created_at").toLocalDateTime(),
                            resultSet.getTimestamp("resolved_at") == null
                                    ? null
                                    : resultSet.getTimestamp("resolved_at").toLocalDateTime()
                    );
                }
            }
        }

        return null;
    }public boolean updateIncident(Incident incident) throws SQLException {

        String sql = "UPDATE incidents SET alert_id = ?, incident_title = ?, priority = ?, status = ?, assigned_to = ?, incident_description = ?, resolved_at = ? WHERE incident_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            if (incident.getAlertId() == null) {
                statement.setNull(1, java.sql.Types.INTEGER);
            } else {
                statement.setInt(1, incident.getAlertId());
            }

            statement.setString(2, incident.getIncidentTitle());
            statement.setString(3, incident.getPriority());
            statement.setString(4, incident.getStatus());

            if (incident.getAssignedTo() == null) {
                statement.setNull(5, java.sql.Types.INTEGER);
            } else {
                statement.setInt(5, incident.getAssignedTo());
            }

            statement.setString(6, incident.getIncidentDescription());

            if (incident.getResolvedAt() == null) {
                statement.setNull(7, java.sql.Types.TIMESTAMP);
            } else {
                statement.setObject(7, incident.getResolvedAt());
            }

            statement.setInt(8, incident.getIncidentId());

            return statement.executeUpdate() > 0;
        }
    }public boolean deleteIncident(int incidentId) throws SQLException {

        String sql = "DELETE FROM incidents WHERE incident_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, incidentId);

            return statement.executeUpdate() > 0;
        }
    }

}