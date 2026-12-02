package com.soc.dao;

import com.soc.config.DBConnection;
import com.soc.model.Alert;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AlertDAO {
    public boolean addAlert(Alert alert) throws SQLException {

        String sql = "INSERT INTO alerts (log_id, alert_title, severity, alert_description, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, alert.getLogId());
            statement.setString(2, alert.getAlertTitle());
            statement.setString(3, alert.getSeverity());
            statement.setString(4, alert.getAlertDescription());
            statement.setString(5, alert.getStatus());

            return statement.executeUpdate() > 0;
        }
    }
    public List<Alert> getAllAlerts() throws SQLException {

        List<Alert> alerts = new ArrayList<>();

        String sql = "SELECT * FROM alerts";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Alert alert = new Alert(
                        resultSet.getInt("alert_id"),
                        resultSet.getInt("log_id"),
                        resultSet.getString("alert_title"),
                        resultSet.getString("severity"),
                        resultSet.getString("alert_description"),
                        resultSet.getString("status"),
                        resultSet.getTimestamp("created_at").toLocalDateTime()
                );

                alerts.add(alert);
            }
        }

        return alerts;
    }public Alert getAlertById(int alertId) throws SQLException {

        String sql = "SELECT * FROM alerts WHERE alert_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, alertId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    return new Alert(
                            resultSet.getInt("alert_id"),
                            resultSet.getInt("log_id"),
                            resultSet.getString("alert_title"),
                            resultSet.getString("severity"),
                            resultSet.getString("alert_description"),
                            resultSet.getString("status"),
                            resultSet.getTimestamp("created_at").toLocalDateTime()
                    );
                }
            }
        }

        return null;
    }public boolean updateAlert(Alert alert) throws SQLException {

        String sql = "UPDATE alerts SET log_id = ?, alert_title = ?, severity = ?, alert_description = ?, status = ? WHERE alert_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, alert.getLogId());
            statement.setString(2, alert.getAlertTitle());
            statement.setString(3, alert.getSeverity());
            statement.setString(4, alert.getAlertDescription());
            statement.setString(5, alert.getStatus());
            statement.setInt(6, alert.getAlertId());

            return statement.executeUpdate() > 0;
        }
    }public boolean deleteAlert(int alertId) throws SQLException {

        String sql = "DELETE FROM alerts WHERE alert_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, alertId);

            return statement.executeUpdate() > 0;
        }
    }

}
