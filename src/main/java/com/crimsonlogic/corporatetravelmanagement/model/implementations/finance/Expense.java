package com.crimsonlogic.corporatetravelmanagement.model.implementations.finance;

import java.time.LocalDate;
import java.util.Objects;
import com.crimsonlogic.corporatetravelmanagement.enums.ExpenseStatus;
public class Expense {

    private String expenseId;
    private String requestId;
    private String employeeId;

    private String category;
    private LocalDate expenseDate;

    private double amount;
    private String description;
    private String receiptNumber;

    private boolean reimbursed;
    private ExpenseStatus status;

    public Expense() {
    }

    public Expense(String expenseId,
                   String requestId,
                   String employeeId,
                   String category,
                   LocalDate expenseDate,
                   double amount,
                   String description,
                   String receiptNumber) {

        this.expenseId = expenseId;
        this.requestId = requestId;
        this.employeeId = employeeId;
        this.category = category;
        this.expenseDate = expenseDate;
        this.amount = amount;
        this.description = description;
        this.receiptNumber = receiptNumber;

        this.reimbursed = false;
        this.status = ExpenseStatus.SUBMITTED;
    }

    public void markReimbursed() {
        this.reimbursed = true;
        this.status = ExpenseStatus.REIMBURSED;
    }

    public boolean isReimbursed() {
        return reimbursed;
    }

    public String getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(String expenseId) {
        this.expenseId = expenseId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(LocalDate expenseDate) {
        this.expenseDate = expenseDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getReceiptNumber() {
        return receiptNumber;
    }

    public void setReceiptNumber(String receiptNumber) {
        this.receiptNumber = receiptNumber;
    }

    public void setReimbursed(boolean reimbursed) {
        this.reimbursed = reimbursed;
    }

    public ExpenseStatus getStatus() {
        return status;
    }

    public void setStatus(ExpenseStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Expense{" +
                "expenseId='" + expenseId + '\'' +
                ", requestId='" + requestId + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", category='" + category + '\'' +
                ", expenseDate=" + expenseDate +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                ", receiptNumber='" + receiptNumber + '\'' +
                ", reimbursed=" + reimbursed +
                ", status='" + status + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof Expense expense)) {
            return false;
        }

        return Objects.equals(expenseId, expense.expenseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(expenseId);
    }
}
