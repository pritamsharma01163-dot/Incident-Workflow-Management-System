package com.incident.model;

import java.time.LocalDateTime;

public class SlaPolicy {

    private long slaPolicyId;
    private String policyName;
    private String priority;

    private int responseTimeMinutes;
    private int resolutionTimeMinutes;

    private boolean active;

    private LocalDateTime createdAt;

    public SlaPolicy() {
    }

    public SlaPolicy(String policyName, String priority,
                     int responseTimeMinutes,
                     int resolutionTimeMinutes,
                     boolean active) {

        this.policyName = policyName;
        this.priority = priority;
        this.responseTimeMinutes = responseTimeMinutes;
        this.resolutionTimeMinutes = resolutionTimeMinutes;
        this.active = active;
    }

    public long getSlaPolicyId() {
        return slaPolicyId;
    }

    public void setSlaPolicyId(long slaPolicyId) {
        this.slaPolicyId = slaPolicyId;
    }

    public String getPolicyName() {
        return policyName;
    }

    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public int getResponseTimeMinutes() {
        return responseTimeMinutes;
    }

    public void setResponseTimeMinutes(int responseTimeMinutes) {
        this.responseTimeMinutes = responseTimeMinutes;
    }

    public int getResolutionTimeMinutes() {
        return resolutionTimeMinutes;
    }

    public void setResolutionTimeMinutes(int resolutionTimeMinutes) {
        this.resolutionTimeMinutes = resolutionTimeMinutes;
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