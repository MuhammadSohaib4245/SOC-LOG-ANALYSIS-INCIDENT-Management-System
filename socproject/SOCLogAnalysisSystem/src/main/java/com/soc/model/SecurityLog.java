package com.soc.model;

import java.time.LocalDateTime;

public class SecurityLog {

    // Attributes
    private int logId;
    private String eventType;
    private String username;
    private String sourceIp;
    private String description;
    private String sourceType;
    private LocalDateTime logTime;

    // Constructor
    public SecurityLog(int logId, String eventType,
                       String username, String sourceIp,
                       String description, String sourceType,
                       LocalDateTime logTime) {

        this.logId = logId;
        this.eventType = eventType;
        this.username = username;
        this.sourceIp = sourceIp;
        this.description = description;
        this.sourceType = sourceType;
        this.logTime = logTime;
    }

    // Getters
    public int getLogId() {
        return logId;
    }

    public String getEventType() {
        return eventType;
    }

    public String getUsername() {
        return username;
    }

    public String getSourceIp() {
        return sourceIp;
    }

    public String getDescription() {
        return description;
    }

    public String getSourceType() {
        return sourceType;
    }

    public LocalDateTime getLogTime() {
        return logTime;
    }

    // Setters
    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    public void setLogTime(LocalDateTime logTime) {
        this.logTime = logTime;
    }
}