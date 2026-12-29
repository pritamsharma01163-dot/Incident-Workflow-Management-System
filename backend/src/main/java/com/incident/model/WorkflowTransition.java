package com.incident.model;

public class WorkflowTransition {

    private long transitionId;

    private String fromStatus;
    private String toStatus;

    private Long requiredRoleId;

    private boolean active;
    private String description;

    public WorkflowTransition() {
    }

    public WorkflowTransition(String fromStatus, String toStatus,
                              Long requiredRoleId,
                              boolean active, String description) {

        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
        this.requiredRoleId = requiredRoleId;
        this.active = active;
        this.description = description;
    }

    public long getTransitionId() {
        return transitionId;
    }

    public void setTransitionId(long transitionId) {
        this.transitionId = transitionId;
    }

    public String getFromStatus() {
        return fromStatus;
    }

    public void setFromStatus(String fromStatus) {
        this.fromStatus = fromStatus;
    }

    public String getToStatus() {
        return toStatus;
    }

    public void setToStatus(String toStatus) {
        this.toStatus = toStatus;
    }

    public Long getRequiredRoleId() {
        return requiredRoleId;
    }

    public void setRequiredRoleId(Long requiredRoleId) {
        this.requiredRoleId = requiredRoleId;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}