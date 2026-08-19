package com.crimsonlogic.corporatetravelmanagement.model.implementations.policy;

import java.util.Objects;

public class TravelPolicy {

    private String policyId;
    private String policyName;
    private String departmentId;

    private double maxTripBudget;

    private boolean active;


    public TravelPolicy() {
    }


    public TravelPolicy(String policyId,
                        String policyName,
                        String departmentId,
                        double maxTripBudget,
                        boolean active) {

        this.policyId = policyId;
        this.policyName = policyName;
        this.departmentId = departmentId;
        this.maxTripBudget = maxTripBudget;
        this.active = active;
    }


    public boolean isWithinTripBudget(
            double estimatedCost) {

        return estimatedCost <= maxTripBudget;
    }


    public String getPolicyId() {
        return policyId;
    }

    public void setPolicyId(String policyId) {
        this.policyId = policyId;
    }

    public String getPolicyName() {
        return policyName;
    }

    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public double getMaxTripBudget() {
        return maxTripBudget;
    }

    public void setMaxTripBudget(double maxTripBudget) {
        this.maxTripBudget = maxTripBudget;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }


    @Override
    public String toString() {

        return "TravelPolicy{" +
                "policyId='" + policyId + '\'' +
                ", policyName='" + policyName + '\'' +
                ", departmentId='" + departmentId + '\'' +
                ", maxTripBudget=" + maxTripBudget +
                ", active=" + active +
                '}';
    }


    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof TravelPolicy policy)) {
            return false;
        }

        return Objects.equals(
                policyId,
                policy.policyId
        );
    }


    @Override
    public int hashCode() {
        return Objects.hash(policyId);
    }
}