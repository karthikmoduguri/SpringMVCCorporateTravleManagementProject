package com.crimsonlogic.corporatetravelmanagement.model.implementations.finance;

import java.time.LocalDate;
import java.util.Objects;

public class Reimbursement {

    private String reimbursementId;
    private String expenseId;
    private String employeeId;

    private double claimedAmount;
    private double approvedAmount;

    private LocalDate submittedDate;
    private LocalDate dueDate;
    private LocalDate processedDate;

    private String status;
    private String paymentMode;

    public Reimbursement() {
    }

    public Reimbursement(String reimbursementId,
                         String expenseId,
                         String employeeId,
                         double claimedAmount,
                         LocalDate submittedDate,
                         LocalDate dueDate) {

        this.reimbursementId = reimbursementId;
        this.expenseId = expenseId;
        this.employeeId = employeeId;
        this.claimedAmount = claimedAmount;
        this.submittedDate = submittedDate;
        this.dueDate = dueDate;

        this.approvedAmount = 0.0;
        this.processedDate = null;
        this.status = "PENDING";
        this.paymentMode = null;
    }

    public void process(double approvedAmount,
                        String paymentMode) {

        this.approvedAmount = approvedAmount;
        this.paymentMode = paymentMode;
        this.processedDate = LocalDate.now();
        this.status = "PROCESSED";
    }

    public boolean isOverdue() {

        return "PENDING".equalsIgnoreCase(status)
                && dueDate != null
                && LocalDate.now().isAfter(dueDate);
    }

    public String getReimbursementId() {
        return reimbursementId;
    }

    public void setReimbursementId(String reimbursementId) {
        this.reimbursementId = reimbursementId;
    }

    public String getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(String expenseId) {
        this.expenseId = expenseId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public double getClaimedAmount() {
        return claimedAmount;
    }

    public void setClaimedAmount(double claimedAmount) {
        this.claimedAmount = claimedAmount;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(double approvedAmount) {
        this.approvedAmount = approvedAmount;
    }

    public LocalDate getSubmittedDate() {
        return submittedDate;
    }

    public void setSubmittedDate(LocalDate submittedDate) {
        this.submittedDate = submittedDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getProcessedDate() {
        return processedDate;
    }

    public void setProcessedDate(LocalDate processedDate) {
        this.processedDate = processedDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    @Override
    public String toString() {
        return "Reimbursement{" +
                "reimbursementId='" + reimbursementId + '\'' +
                ", expenseId='" + expenseId + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", claimedAmount=" + claimedAmount +
                ", approvedAmount=" + approvedAmount +
                ", submittedDate=" + submittedDate +
                ", dueDate=" + dueDate +
                ", processedDate=" + processedDate +
                ", status='" + status + '\'' +
                ", paymentMode='" + paymentMode + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof Reimbursement reimbursement)) {
            return false;
        }

        return Objects.equals(
                reimbursementId,
                reimbursement.reimbursementId
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(reimbursementId);
    }
}
