package com.crimsonlogic.corporatetravelmanagement.model.implementations.employee;


import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.User;

public class Admin extends User {

    public Admin() {
        setRole(Role.ADMIN);
    }

    public Admin(String userId,
                 String username,
                 String password,
                 String name,
                 String email,
                 String mobileNumber,
                 boolean active) {

        super(userId,
                username,
                password,
                name,
                email,
                mobileNumber,
                Role.ADMIN,
                active);
    }

    public void addEmployee() {
    }

    public void addManager() {
    }

    public void addDepartment() {
    }

    public void addTravelPolicy() {
    }

    public void deactivateUser() {
    }
}