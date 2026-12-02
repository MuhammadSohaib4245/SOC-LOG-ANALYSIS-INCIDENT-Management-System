package com.soc.dao;

import com.soc.config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardDAO {

    public int getTotalLogs() throws SQLException {
        return getCount("SELECT COUNT(*) FROM security_logs");
    }

    public int getTotalAlerts() throws SQLException {
        return getCount("SELECT COUNT(*) FROM alerts");
    }

    public int getOpenIncidents() throws SQLException {
        return getCount(
                "SELECT COUNT(*) FROM incidents WHERE status = 'Open'"
        );
    }

    public int getResolvedIncidents() throws SQLException {
        return getCount(
                "SELECT COUNT(*) FROM incidents WHERE status = 'Resolved'"
        );
    }

    public int getAlertsBySeverity(String severity) throws SQLException {

        String sql = "SELECT COUNT(*) FROM alerts WHERE severity = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, severity);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return result.getInt(1);
                }
            }
        }

        return 0;
    }

    private int getCount(String sql) throws SQLException {

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                return result.getInt(1);
            }
        }

        return 0;
    }
}