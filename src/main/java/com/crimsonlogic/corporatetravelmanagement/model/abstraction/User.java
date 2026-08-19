package com.crimsonlogic.corporatetravelmanagement.model.abstraction;

import com.crimsonlogic.corporatetravelmanagement.enums.Role;

public abstract class User {

    protected String userId;

    protected String username;
    protected String password;

    protected String name;

    protected String email;
    protected String mobileNumber;

    protected Role role;

    protected boolean active;

    public User() {
    }

    public User(String userId,
                String username,
                String password,
                String name,
                String email,
                String mobileNumber,
                Role role,
                boolean active) {

        this.userId = userId;
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.role = role;
        this.active = active;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
