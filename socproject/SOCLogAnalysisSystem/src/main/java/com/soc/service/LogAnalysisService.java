package com.soc.service;

import com.soc.dao.AlertDAO;
import com.soc.dao.SecurityLogDAO;
import com.soc.model.Alert;
import com.soc.model.SecurityLog;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class LogAnalysisService {

    private final SecurityLogDAO logDAO = new SecurityLogDAO();
    private final AlertDAO alertDAO = new AlertDAO();

    public int analyzeLogs() throws SQLException {

        List<SecurityLog> logs = logDAO.getAllSecurityLogs();
        List<Alert> existingAlerts = alertDAO.getAllAlerts();

        int alertsCreated = 0;

        for (SecurityLog log : logs) {

            if (alreadyAnalyzed(log.getLogId(), existingAlerts)) {
                continue;
            }

            Alert alert = detectThreat(log);

            if (alert != null && alertDAO.addAlert(alert)) {
                alertsCreated++;
            }
        }

        return alertsCreated;
    }

    private boolean alreadyAnalyzed(
            int logId,
            List<Alert> existingAlerts
    ) {

        for (Alert alert : existingAlerts) {

            if (alert.getLogId() == logId) {
                return true;
            }
        }

        return false;
    }

    private Alert detectThreat(SecurityLog log) {

        String event = log.getEventType() == null
                ? ""
                : log.getEventType().toLowerCase();

        String description = log.getDescription() == null
                ? ""
                : log.getDescription().toLowerCase();

        String title = null;
        String severity = null;
        String details = null;

        if (event.contains("failed login")
                || description.contains("multiple failed login")) {

            title = "Suspicious Login Activity";
            severity = "High";
            details = "Repeated failed login activity detected.";
        }

        else if (event.contains("malware")
                || description.contains("malware")) {

            title = "Possible Malware Activity";
            severity = "Critical";
            details = "Malware-related indicator found in the log.";
        }

        else if (event.contains("unauthorized")
                || description.contains("unauthorized access")) {

            title = "Unauthorized Access Indicator";
            severity = "High";
            details = "Unauthorized access indicator detected.";
        }

        else if (event.contains("firewall")
                && description.contains("blocked")) {

            title = "Firewall Block Event";
            severity = "Medium";
            details = "Firewall blocked an event.";
        }

        if (title == null) {
            return null;
        }

        return new Alert(
                0,
                log.getLogId(),
                title,
                severity,
                details,
                "New",
                LocalDateTime.now()
        );
    }
}