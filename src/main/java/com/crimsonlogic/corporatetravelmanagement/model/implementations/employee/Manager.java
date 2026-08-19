package com.crimsonlogic.corporatetravelmanagement.model.implementations.employee;

import com.crimsonlogic.corporatetravelmanagement.enums.Role;

public class Manager extends Employee {

    public Manager() {

        setRole(Role.MANAGER);
    }

    public Manager(String userId,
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
                designation,
                managerId,
                department,
                active);

        setRole(Role.MANAGER);
    }

    public void approveTravelRequest() {

    }

    public void rejectTravelRequest() {

    }

}