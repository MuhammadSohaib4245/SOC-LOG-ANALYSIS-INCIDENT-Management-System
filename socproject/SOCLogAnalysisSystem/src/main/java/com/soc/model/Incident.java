package com.soc.model;

import java.time.LocalDateTime;

public class Incident {

    // Attributes
    private int incidentId;
    private Integer alertId;
    private String incidentTitle;
    private String priority;
    private String status;
    private Integer assignedTo;
    private String incidentDescription;
    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;

    // Constructor
    public Incident(int incidentId, Integer alertId,
                    String incidentTitle, String priority,
                    String status, Integer assignedTo,
                    String incidentDescription,
                    LocalDateTime createdAt,
                    LocalDateTime resolvedAt) {

        this.incidentId = incidentId;
        this.alertId = alertId;
        this.incidentTitle = incidentTitle;
        this.priority = priority;
        this.status = status;
        this.assignedTo = assignedTo;
        this.incidentDescription = incidentDescription;
        this.createdAt = createdAt;
        this.resolvedAt = resolvedAt;
    }

    // Getters
    public int getIncidentId() {
        return incidentId;
    }

    public Integer getAlertId() {
        return alertId;
    }

    public String getIncidentTitle() {
        return incidentTitle;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public Integer getAssignedTo() {
        return assignedTo;
    }

    public String getIncidentDescription() {
        return incidentDescription;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    // Setters
    public void setIncidentTitle(String incidentTitle) {
        this.incidentTitle = incidentTitle;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAssignedTo(Integer assignedTo) {
        this.assignedTo = assignedTo;
    }

    public void setIncidentDescription(String incidentDescription) {
        this.incidentDescription = incidentDescription;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }
}