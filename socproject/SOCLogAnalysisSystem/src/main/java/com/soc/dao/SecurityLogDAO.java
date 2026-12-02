package com.soc.dao;

import com.soc.config.DBConnection;
import com.soc.model.SecurityLog;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SecurityLogDAO {
    public boolean addSecurityLog(SecurityLog log) throws SQLException {

    String sql = "INSERT INTO security_logs (event_type, username, source_ip, description, source_type, log_time) VALUES (?, ?, ?, ?, ?, ?)";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, log.getEventType());
        statement.setString(2, log.getUsername());
        statement.setString(3, log.getSourceIp());
        statement.setString(4, log.getDescription());
        statement.setString(5, log.getSourceType());
        statement.setObject(6, log.getLogTime());

        return statement.executeUpdate() > 0;
    }
}
    public List<SecurityLog> getAllSecurityLogs() throws SQLException {

        List<SecurityLog> logs = new ArrayList<>();

        String sql = "SELECT * FROM security_logs";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                SecurityLog log = new SecurityLog(
                        resultSet.getInt("log_id"),
                        resultSet.getString("event_type"),
                        resultSet.getString("username"),
                        resultSet.getString("source_ip"),
                        resultSet.getString("description"),
                        resultSet.getString("source_type"),
                        resultSet.getTimestamp("log_time").toLocalDateTime()
                );

                logs.add(log);
            }
        }

        return logs;
    }public SecurityLog getSecurityLogById(int logId) throws SQLException {

        String sql = "SELECT * FROM security_logs WHERE log_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, logId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    return new SecurityLog(
                            resultSet.getInt("log_id"),
                            resultSet.getString("event_type"),
                            resultSet.getString("username"),
                            resultSet.getString("source_ip"),
                            resultSet.getString("description"),
                            resultSet.getString("source_type"),
                            resultSet.getTimestamp("log_time").toLocalDateTime()
                    );
                }
            }
        }

        return null;
    }public boolean updateSecurityLog(SecurityLog log) throws SQLException {

        String sql = "UPDATE security_logs SET event_type = ?, username = ?, source_ip = ?, description = ?, source_type = ?, log_time = ? WHERE log_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, log.getEventType());
            statement.setString(2, log.getUsername());
            statement.setString(3, log.getSourceIp());
            statement.setString(4, log.getDescription());
            statement.setString(5, log.getSourceType());
            statement.setObject(6, log.getLogTime());
            statement.setInt(7, log.getLogId());

            return statement.executeUpdate() > 0;
        }
    }public boolean deleteSecurityLog(int logId) throws SQLException {

        String sql = "DELETE FROM security_logs WHERE log_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, logId);

            return statement.executeUpdate() > 0;
        }
    }
}
