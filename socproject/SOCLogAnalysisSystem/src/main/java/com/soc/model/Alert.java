package com.soc.model;

import java.time.LocalDateTime;

public class Alert {

    // Attributes
    private int alertId;
    private int logId;
    private String alertTitle;
    private String severity;
    private String alertDescription;
    private String status;
    private LocalDateTime createdAt;

    // Constructor
    public Alert(int alertId, int logId, String alertTitle,
                 String severity, String alertDescription,
                 String status, LocalDateTime createdAt) {

        this.alertId = alertId;
        this.logId = logId;
        this.alertTitle = alertTitle;
        this.severity = severity;
        this.alertDescription = alertDescription;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Getters
    public int getAlertId() {
        return alertId;
    }

    public int getLogId() {
        return logId;
    }

    public String getAlertTitle() {
        return alertTitle;
    }

    public String getSeverity() {
        return severity;
    }

    public String getAlertDescription() {
        return alertDescription;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setAlertTitle(String alertTitle) {
        this.alertTitle = alertTitle;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public void setAlertDescription(String alertDescription) {
        this.alertDescription = alertDescription;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}