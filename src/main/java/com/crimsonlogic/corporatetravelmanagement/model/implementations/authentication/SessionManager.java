package com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication;

public final class SessionManager {

    private static LoginUser currentUser;

    private SessionManager() {

    }

    public static void login(LoginUser loginUser) {

        currentUser = loginUser;
    }

    public static void logout() {

        currentUser = null;
    }

    public static LoginUser getCurrentUser() {

        return currentUser;
    }

    public static boolean isLoggedIn() {

        return currentUser != null;
    }

    public static boolean isAdmin() {

        return isLoggedIn()
                && currentUser.getRole().name().equals("ADMIN");
    }

    public static boolean isManager() {

        return isLoggedIn()
                && currentUser.getRole().name().equals("MANAGER");
    }

    public static boolean isEmployee() {

        return isLoggedIn()
                && currentUser.getRole().name().equals("EMPLOYEE");
    }
}
