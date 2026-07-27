package com.crimsonlogic.corporatetravelmanagement.model.implementations.employee;

import java.util.Objects;

public class Employee implements Comparable<Employee> {

    private String employeeId;
    private String employeeName;

    private String email;
    private String mobileNumber;

    private String designation;
    private String role;

    private String managerId;

    private Department department;

    private boolean active;

    public Employee() {
    }

    public Employee(String employeeId,
                    String employeeName,
                    String email,
                    String mobileNumber,
                    String designation,
                    String role,
                    String managerId,
                    Department department,
                    boolean active) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.designation = designation;
        this.role = role;
        this.managerId = managerId;
        this.department = department;
        this.active = active;
    }

    @Override
    public int compareTo(Employee other) {
        return this.employeeId.compareTo(other.employeeId);
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getManagerId() {
        return managerId;
    }

    public void setManagerId(String managerId) {
        this.managerId = managerId;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId='" + employeeId + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", email='" + email + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", designation='" + designation + '\'' +
                ", role='" + role + '\'' +
                ", managerId='" + managerId + '\'' +
                ", department=" +
                (department != null ? department.getDepartmentName() : null) +
                ", active=" + active +
                '}';
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof Employee employee)) {
            return false;
        }

        return Objects.equals(employeeId, employee.employeeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }
}
