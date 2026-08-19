package com.crimsonlogic.corporatetravelmanagement.model.implementations.travel;

import java.time.LocalDateTime;
import java.util.Objects;
import com.crimsonlogic.corporatetravelmanagement.enums.ApprovalStatus;
public class Approval implements Comparable<Approval> {

    private String approvalId;
    private String requestId;
    private String approverId;

    private int priority;

    private ApprovalStatus status;
    private String remarks;

    private LocalDateTime requestedAt;
    private LocalDateTime actionDate;


    public Approval() {
    }


    public Approval(String approvalId,
                    String requestId,
                    String approverId,
                    int priority,
                    LocalDateTime requestedAt) {

        this.approvalId = approvalId;
        this.requestId = requestId;
        this.approverId = approverId;
        this.priority = priority;
        this.requestedAt = requestedAt;

        this.status=ApprovalStatus.PENDING;
    }


    public void approve(String remarks) {

        this.status=ApprovalStatus.APPROVED;
        this.remarks = remarks;
        this.actionDate = LocalDateTime.now();
    }


    public void reject(String remarks) {

        this.status=ApprovalStatus.REJECTED;
        this.remarks = remarks;
        this.actionDate = LocalDateTime.now();
    }


    public boolean isPending() {

        return status==ApprovalStatus.PENDING;
    }


    /*
     * PriorityQueue uses this ordering.
     * 1 -> High
     * 2 -> Medium
     * 3 -> Low
     */
    @Override
    public int compareTo(Approval other) {

        int priorityComparison =
                Integer.compare(
                        this.priority,
                        other.priority
                );

        if (priorityComparison != 0) {
            return priorityComparison;
        }

        return this.requestedAt
                .compareTo(other.requestedAt);
    }


    public String getApprovalId() {
        return approvalId;
    }

    public void setApprovalId(String approvalId) {
        this.approvalId = approvalId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getApproverId() {
        return approverId;
    }

    public void setApproverId(String approverId) {
        this.approverId = approverId;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public ApprovalStatus getStatus() {
        return status;
    }

    public void setStatus(
            ApprovalStatus status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(LocalDateTime requestedAt) {
        this.requestedAt = requestedAt;
    }

    public LocalDateTime getActionDate() {
        return actionDate;
    }

    public void setActionDate(LocalDateTime actionDate) {
        this.actionDate = actionDate;
    }


    @Override
    public String toString() {

        return "Approval{" +
                "approvalId='" + approvalId + '\'' +
                ", requestId='" + requestId + '\'' +
                ", approverId='" + approverId + '\'' +
                ", priority=" + priority +
                ", status='" + status + '\'' +
                ", remarks='" + remarks + '\'' +
                ", requestedAt=" + requestedAt +
                ", actionDate=" + actionDate +
                '}';
    }


    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof Approval approval)) {
            return false;
        }

        return Objects.equals(
                approvalId,
                approval.approvalId
        );
    }


    @Override
    public int hashCode() {
        return Objects.hash(approvalId);
    }
}