package com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication;

import com.crimsonlogic.corporatetravelmanagement.enums.Role;

public class LoginUser {

    private String userId;
    private String username;
    private String password;
    private Role role;
    private boolean active;

    public LoginUser() {
    }

    public LoginUser(String userId,
                     String username,
                     String password,
                     Role role,
                     boolean active) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
        this.active = active;
    }

    // Getters & Setters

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