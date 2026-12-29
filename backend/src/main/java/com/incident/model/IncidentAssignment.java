package com.incident.model;

import java.time.LocalDateTime;

public class IncidentAssignment {

    private long assignmentId;
    private long incidentId;
    private long teamId;
    private Long engineerId;
    private long assignedBy;

    private LocalDateTime assignedAt;
    private LocalDateTime unassignedAt;

    private String remarks;

    public IncidentAssignment() {
    }

    public IncidentAssignment(long incidentId, long teamId,
                              Long engineerId, long assignedBy,
                              String remarks) {

        this.incidentId = incidentId;
        this.teamId = teamId;
        this.engineerId = engineerId;
        this.assignedBy = assignedBy;
        this.remarks = remarks;
    }

    public long getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(long assignmentId) {
        this.assignmentId = assignmentId;
    }

    public long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(long incidentId) {
        this.incidentId = incidentId;
    }

    public long getTeamId() {
        return teamId;
    }

    public void setTeamId(long teamId) {
        this.teamId = teamId;
    }

    public Long getEngineerId() {
        return engineerId;
    }

    public void setEngineerId(Long engineerId) {
        this.engineerId = engineerId;
    }

    public long getAssignedBy() {
        return assignedBy;
    }

    public void setAssignedBy(long assignedBy) {
        this.assignedBy = assignedBy;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(LocalDateTime assignedAt) {
        this.assignedAt = assignedAt;
    }

    public LocalDateTime getUnassignedAt() {
        return unassignedAt;
    }

    public void setUnassignedAt(LocalDateTime unassignedAt) {
        this.unassignedAt = unassignedAt;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}