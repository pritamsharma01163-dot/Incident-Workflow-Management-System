package com.incident.model;

import java.time.LocalDateTime;

public class IncidentComment {

    private long commentId;
    private long incidentId;
    private long userId;

    private String commentText;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public IncidentComment() {
    }

    public IncidentComment(long incidentId, long userId,
                           String commentText) {

        this.incidentId = incidentId;
        this.userId = userId;
        this.commentText = commentText;
    }

    public long getCommentId() {
        return commentId;
    }

    public void setCommentId(long commentId) {
        this.commentId = commentId;
    }

    public long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(long incidentId) {
        this.incidentId = incidentId;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getCommentText() {
        return commentText;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}