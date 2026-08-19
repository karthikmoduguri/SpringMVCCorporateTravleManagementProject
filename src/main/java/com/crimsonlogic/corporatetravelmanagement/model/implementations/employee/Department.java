package com.crimsonlogic.corporatetravelmanagement.model.implementations.employee;

import java.util.Objects;

public class Department {

    private String departmentId;

    private String departmentName;

    private String location;

    private double travelBudget;

    private boolean active;

    public Department() {
    }

    public Department(String departmentId,
                      String departmentName,
                      String location,
                      double travelBudget,
                      boolean active) {

        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.location = location;
        this.travelBudget = travelBudget;
        this.active = active;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getTravelBudget() {
        return travelBudget;
    }

    public void setTravelBudget(double travelBudget) {
        this.travelBudget = travelBudget;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void activateDepartment() {
        this.active = true;
    }

    public void deactivateDepartment() {
        this.active = false;
    }

    @Override
    public String toString() {

        return "Department{" +
                "departmentId='" + departmentId + '\'' +
                ", departmentName='" + departmentName + '\'' +
                ", location='" + location + '\'' +
                ", travelBudget=" + travelBudget +
                ", active=" + active +
                '}';
    }

    @Override
    public boolean equals(Object o) {

        if (this == o)
            return true;

        if (!(o instanceof Department department))
            return false;

        return Objects.equals(departmentId,
                department.departmentId);
    }

    @Override
    public int hashCode() {

        return Objects.hash(departmentId);
    }

}