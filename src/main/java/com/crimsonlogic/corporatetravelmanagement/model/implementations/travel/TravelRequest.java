package com.crimsonlogic.corporatetravelmanagement.model.implementations.travel;

import com.crimsonlogic.corporatetravelmanagement.model.interfaces.Approvable;
import com.crimsonlogic.corporatetravelmanagement.model.interfaces.Cancellable;
import com.crimsonlogic.corporatetravelmanagement.model.interfaces.PolicyValidatable;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.policy.TravelPolicy;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import com.crimsonlogic.corporatetravelmanagement.enums.TravelRequestStatus;
public class TravelRequest implements Approvable,
        Cancellable,
        PolicyValidatable,
        Comparable<TravelRequest> {

    private String requestId;
    private String employeeId;

    private String source;
    private String destination;
    private String purpose;

    private LocalDate requestDate;
    private LocalDate departureDate;
    private LocalDate returnDate;

    private double estimatedCost;
    private double actualCost;

    private int priority;
    private TravelRequestStatus status;

    private boolean policyViolated;
    private String cancellationReason;

    public TravelRequest() {

        this.actualCost = 0.0;

        this.status =
                TravelRequestStatus.PENDING;

        this.policyViolated = false;

        this.cancellationReason = null;
    }

    public TravelRequest(String requestId,
                         String employeeId,
                         String source,
                         String destination,
                         String purpose,
                         LocalDate requestDate,
                         LocalDate departureDate,
                         LocalDate returnDate,
                         double estimatedCost,
                         int priority) {

        this.requestId = requestId;
        this.employeeId = employeeId;
        this.source = source;
        this.destination = destination;
        this.purpose = purpose;
        this.requestDate = requestDate;
        this.departureDate = departureDate;
        this.returnDate = returnDate;
        this.estimatedCost = estimatedCost;
        this.priority = priority;

        this.actualCost = 0.0;
        this.status=TravelRequestStatus.PENDING;
        this.policyViolated = false;
        this.cancellationReason = null;
    }

    @Override
    public void approve(String approverId, String remarks) {
        this.status=TravelRequestStatus.APPROVED;
    }

    @Override
    public void reject(String approverId, String remarks) {
        this.status=TravelRequestStatus.REJECTED;
    }

    @Override
    public boolean cancel(String reason) {

        if (status==TravelRequestStatus.COMPLETED ||
                status==TravelRequestStatus.CANCELLED) {
            return false;
        }

        this.status=TravelRequestStatus.CANCELLED;
        this.cancellationReason = reason;

        return true;
    }

    @Override
    public boolean validatePolicy(TravelPolicy policy) {

        if (policy == null || !policy.isActive()) {
            this.policyViolated = true;
            return false;
        }

        boolean valid =
                policy.isWithinTripBudget(this.estimatedCost);

        this.policyViolated = !valid;

        return valid;
    }

    public long calculateTripDuration() {

        if (departureDate == null || returnDate == null) {
            return 0;
        }

        return ChronoUnit.DAYS.between(
                departureDate,
                returnDate
        ) + 1;
    }

    @Override
    public int compareTo(TravelRequest other) {
        return this.departureDate.compareTo(other.departureDate);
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(LocalDate departureDate) {
        this.departureDate = departureDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(double estimatedCost) {
        this.estimatedCost = estimatedCost;
    }

    public double getActualCost() {
        return actualCost;
    }

    public void setActualCost(double actualCost) {
        this.actualCost = actualCost;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public TravelRequestStatus getStatus() {
        return status;
    }

    public void setStatus(
            TravelRequestStatus status) {
        this.status=status;
    }

    public boolean isPolicyViolated() {
        return policyViolated;
    }

    public void setPolicyViolated(boolean policyViolated) {
        this.policyViolated = policyViolated;
    }

    public String getCancellationReason() {
        return cancellationReason;
    }

    public void setCancellationReason(String cancellationReason) {
        this.cancellationReason = cancellationReason;
    }

    @Override
    public String toString() {
        return "TravelRequest{" +
                "requestId='" + requestId + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", purpose='" + purpose + '\'' +
                ", requestDate=" + requestDate +
                ", departureDate=" + departureDate +
                ", returnDate=" + returnDate +
                ", estimatedCost=" + estimatedCost +
                ", actualCost=" + actualCost +
                ", priority=" + priority +
                ", status='" + status + '\'' +
                ", policyViolated=" + policyViolated +
                ", cancellationReason='" + cancellationReason + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof TravelRequest request)) {
            return false;
        }

        return Objects.equals(requestId, request.requestId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(requestId);
    }
}