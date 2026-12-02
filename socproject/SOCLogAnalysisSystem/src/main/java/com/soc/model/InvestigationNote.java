package com.soc.model;

import java.time.LocalDateTime;

public class InvestigationNote {

    // Attributes
    private int noteId;
    private int incidentId;
    private Integer userId;
    private String note;
    private LocalDateTime createdAt;

    // Constructor
    public InvestigationNote(int noteId, int incidentId,
                             Integer userId, String note,
                             LocalDateTime createdAt) {

        this.noteId = noteId;
        this.incidentId = incidentId;
        this.userId = userId;
        this.note = note;
        this.createdAt = createdAt;
    }

    // Getters
    public int getNoteId() {
        return noteId;
    }

    public int getIncidentId() {
        return incidentId;
    }

    public Integer getUserId() {
        return userId;
    }

    public String getNote() {
        return note;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setNote(String note) {
        this.note = note;
    }
}