package com.incident.model;

import java.time.LocalDateTime;

public class ApprovalRequest {

    private long approvalId;
    private long incidentId;
    private long requestedBy;
    private long approverId;

    private String approvalType;
    private String status;
    private String requestReason;

    private LocalDateTime createdAt;
    private LocalDateTime decidedAt;

    public ApprovalRequest() {
    }

    public ApprovalRequest(long incidentId, long requestedBy,
                           long approverId, String approvalType,
                           String status, String requestReason) {

        this.incidentId = incidentId;
        this.requestedBy = requestedBy;
        this.approverId = approverId;
        this.approvalType = approvalType;
        this.status = status;
        this.requestReason = requestReason;
    }

    public long getApprovalId() {
        return approvalId;
    }

    public void setApprovalId(long approvalId) {
        this.approvalId = approvalId;
    }

    public long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(long incidentId) {
        this.incidentId = incidentId;
    }

    public long getRequestedBy() {
        return requestedBy;
    }

    public void setRequestedBy(long requestedBy) {
        this.requestedBy = requestedBy;
    }

    public long getApproverId() {
        return approverId;
    }

    public void setApproverId(long approverId) {
        this.approverId = approverId;
    }

    public String getApprovalType() {
        return approvalType;
    }

    public void setApprovalType(String approvalType) {
        this.approvalType = approvalType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRequestReason() {
        return requestReason;
    }

    public void setRequestReason(String requestReason) {
        this.requestReason = requestReason;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getDecidedAt() {
        return decidedAt;
    }

    public void setDecidedAt(LocalDateTime decidedAt) {
        this.decidedAt = decidedAt;
    }
}