package com.incident.model;

import java.time.LocalDateTime;

public class ApprovalAction {

    private long actionId;
    private long approvalId;
    private long actionBy;

    private String actionType;
    private String remarks;

    private LocalDateTime createdAt;

    public ApprovalAction() {
    }

    public ApprovalAction(long approvalId, long actionBy,
                          String actionType, String remarks) {

        this.approvalId = approvalId;
        this.actionBy = actionBy;
        this.actionType = actionType;
        this.remarks = remarks;
    }

    public long getActionId() {
        return actionId;
    }

    public void setActionId(long actionId) {
        this.actionId = actionId;
    }

    public long getApprovalId() {
        return approvalId;
    }

    public void setApprovalId(long approvalId) {
        this.approvalId = approvalId;
    }

    public long getActionBy() {
        return actionBy;
    }

    public void setActionBy(long actionBy) {
        this.actionBy = actionBy;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}