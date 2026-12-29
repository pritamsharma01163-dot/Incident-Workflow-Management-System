package com.incident.model;

import java.time.LocalDateTime;

public class TeamMember {

    private long teamMemberId;
    private long teamId;
    private long userId;
    private LocalDateTime joinedAt;

    public TeamMember() {
    }

    public TeamMember(long teamId, long userId) {
        this.teamId = teamId;
        this.userId = userId;
    }

    public long getTeamMemberId() {
        return teamMemberId;
    }

    public void setTeamMemberId(long teamMemberId) {
        this.teamMemberId = teamMemberId;
    }

    public long getTeamId() {
        return teamId;
    }

    public void setTeamId(long teamId) {
        this.teamId = teamId;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(LocalDateTime joinedAt) {
        this.joinedAt = joinedAt;
    }
}