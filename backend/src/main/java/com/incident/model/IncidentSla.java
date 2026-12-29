package com.incident.model;

import java.time.LocalDateTime;

public class IncidentSla {

    private long incidentSlaId;
    private long incidentId;
    private long slaPolicyId;

    private LocalDateTime responseDeadline;
    private LocalDateTime resolutionDeadline;

    private LocalDateTime respondedAt;
    private LocalDateTime resolvedAt;

    private boolean responseBreached;
    private boolean resolutionBreached;

    private LocalDateTime createdAt;

    public IncidentSla() {
    }

    public IncidentSla(long incidentId, long slaPolicyId,
                       LocalDateTime responseDeadline,
                       LocalDateTime resolutionDeadline) {

        this.incidentId = incidentId;
        this.slaPolicyId = slaPolicyId;
        this.responseDeadline = responseDeadline;
        this.resolutionDeadline = resolutionDeadline;
    }

    public long getIncidentSlaId() {
        return incidentSlaId;
    }

    public void setIncidentSlaId(long incidentSlaId) {
        this.incidentSlaId = incidentSlaId;
    }

    public long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(long incidentId) {
        this.incidentId = incidentId;
    }

    public long getSlaPolicyId() {
        return slaPolicyId;
    }

    public void setSlaPolicyId(long slaPolicyId) {
        this.slaPolicyId = slaPolicyId;
    }

    public LocalDateTime getResponseDeadline() {
        return responseDeadline;
    }

    public void setResponseDeadline(LocalDateTime responseDeadline) {
        this.responseDeadline = responseDeadline;
    }

    public LocalDateTime getResolutionDeadline() {
        return resolutionDeadline;
    }

    public void setResolutionDeadline(LocalDateTime resolutionDeadline) {
        this.resolutionDeadline = resolutionDeadline;
    }

    public LocalDateTime getRespondedAt() {
        return respondedAt;
    }

    public void setRespondedAt(LocalDateTime respondedAt) {
        this.respondedAt = respondedAt;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

    public boolean isResponseBreached() {
        return responseBreached;
    }

    public void setResponseBreached(boolean responseBreached) {
        this.responseBreached = responseBreached;
    }

    public boolean isResolutionBreached() {
        return resolutionBreached;
    }

    public void setResolutionBreached(boolean resolutionBreached) {
        this.resolutionBreached = resolutionBreached;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}