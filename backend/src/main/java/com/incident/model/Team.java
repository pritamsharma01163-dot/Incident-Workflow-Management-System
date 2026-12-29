package com.incident.model;

import java.time.LocalDateTime;

public class Team {

    private long teamId;
    private String teamName;
    private String description;
    private boolean active;
    private LocalDateTime createdAt;

    public Team() {
    }

    public Team(String teamName, String description, boolean active) {
        this.teamName = teamName;
        this.description = description;
        this.active = active;
    }

    public long getTeamId() {
        return teamId;
    }

    public void setTeamId(long teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}