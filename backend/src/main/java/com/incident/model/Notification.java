package com.incident.model;

import java.time.LocalDateTime;

public class Notification {

    private long notificationId;
    private long userId;
    private Long incidentId;

    private String title;
    private String message;

    private boolean read;

    private LocalDateTime createdAt;

    public Notification() {
    }

    public Notification(long userId, Long incidentId,
                        String title, String message) {

        this.userId = userId;
        this.incidentId = incidentId;
        this.title = title;
        this.message = message;
    }

    public long getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(long notificationId) {
        this.notificationId = notificationId;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public Long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(Long incidentId) {
        this.incidentId = incidentId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}