package com.crimsonlogic.corporatetravelmanagement.model.implementations.payment;

import com.crimsonlogic.corporatetravelmanagement.enums.PaymentMethod;
import com.crimsonlogic.corporatetravelmanagement.enums.PaymentPurpose;
import com.crimsonlogic.corporatetravelmanagement.enums.PaymentStatus;

import java.time.LocalDateTime;

public class Payment {

    private String paymentId;

    private String bookingId;

    private String travelRequestId;

    private String employeeId;

    private double amount;

    private PaymentMethod paymentMethod;

    private PaymentPurpose paymentPurpose;

    private PaymentStatus status;

    private String transactionId;

    private LocalDateTime paymentDate;

    private String failureReason;

    public Payment() {
    }

    public Payment(String paymentId,
                   String bookingId,
                   String travelRequestId,
                   String employeeId,
                   double amount,
                   PaymentMethod paymentMethod,
                   PaymentPurpose paymentPurpose) {

        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.travelRequestId = travelRequestId;
        this.employeeId = employeeId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentPurpose = paymentPurpose;
        this.status = PaymentStatus.PENDING;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getTravelRequestId() {
        return travelRequestId;
    }

    public void setTravelRequestId(String travelRequestId) {
        this.travelRequestId = travelRequestId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public PaymentPurpose getPaymentPurpose() {
        return paymentPurpose;
    }

    public void setPaymentPurpose(
            PaymentPurpose paymentPurpose) {

        this.paymentPurpose = paymentPurpose;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(
            String transactionId) {

        this.transactionId = transactionId;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(
            LocalDateTime paymentDate) {

        this.paymentDate = paymentDate;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public void setFailureReason(
            String failureReason) {

        this.failureReason = failureReason;
    }
}