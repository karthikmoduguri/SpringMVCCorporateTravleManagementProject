package com.crimsonlogic.corporatetravelmanagement.model.implementations.employee;

import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.User;

import java.util.Objects;

public class Employee extends User
        implements Comparable<Employee> {

    private String designation;

    private String managerId;

    private Department department;

    public Employee() {

        setRole(Role.EMPLOYEE);
    }

    public Employee(String userId,
                    String username,
                    String password,
                    String name,
                    String email,
                    String mobileNumber,
                    String designation,
                    String managerId,
                    Department department,
                    boolean active) {

        super(userId,
                username,
                password,
                name,
                email,
                mobileNumber,
                Role.EMPLOYEE,
                active);

        this.designation = designation;
        this.managerId = managerId;
        this.department = department;
    }

    @Override
    public int compareTo(Employee other) {

        return getEmployeeId().compareTo(other.getEmployeeId());
    }

    /*
     * =====================================================
     * Compatibility Methods
     * Existing services need not change.
     * =====================================================
     */

    public String getEmployeeId() {
        return getUserId();
    }

    public void setEmployeeId(String employeeId) {
        setUserId(employeeId);
    }

    public String getEmployeeName() {
        return getName();
    }

    public void setEmployeeName(String employeeName) {
        setName(employeeName);
    }

    @Override
    public String getEmail() {
        return super.getEmail();
    }

    @Override
    public void setEmail(String email) {
        super.setEmail(email);
    }

    @Override
    public String getMobileNumber() {
        return super.getMobileNumber();
    }

    @Override
    public void setMobileNumber(String mobileNumber) {
        super.setMobileNumber(mobileNumber);
    }

    @Override
    public boolean isActive() {
        return super.isActive();
    }

    @Override
    public void setActive(boolean active) {
        super.setActive(active);
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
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

    @Override
    public String toString() {

        return "Employee{" +
                "employeeId='" + getEmployeeId() + '\'' +
                ", employeeName='" + getEmployeeName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", mobileNumber='" + getMobileNumber() + '\'' +
                ", designation='" + designation + '\'' +
                ", role='" + getRole() + '\'' +
                ", managerId='" + managerId + '\'' +
                ", department=" +
                (department != null
                        ? department.getDepartmentName()
                        : null) +
                ", active=" + isActive() +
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

        return Objects.equals(
                getEmployeeId(),
                employee.getEmployeeId()
        );
    }

    @Override
    public int hashCode() {

        return Objects.hash(getEmployeeId());
    }

}