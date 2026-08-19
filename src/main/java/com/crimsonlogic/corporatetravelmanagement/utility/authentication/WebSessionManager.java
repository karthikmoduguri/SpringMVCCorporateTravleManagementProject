package com.crimsonlogic.corporatetravelmanagement.utility.authentication;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;

import javax.servlet.http.HttpSession;

public final class WebSessionManager {

    private static final String LOGGED_IN_USER =
            "loggedInUser";

    private WebSessionManager() {
    }

    // ========================================
    // LOGIN USER
    // ========================================

    public static void login(
            HttpSession session,
            LoginUser loginUser) {

        session.setAttribute(
                LOGGED_IN_USER,
                loginUser
        );
    }

    // ========================================
    // CURRENT USER
    // ========================================

    public static LoginUser getCurrentUser(
            HttpSession session) {

        if (session == null) {
            return null;
        }
        Object user =
                session.getAttribute(
                        LOGGED_IN_USER
                );

        if (user instanceof LoginUser loginUser) {
            return loginUser;
        }

        return null;
    }

    // ========================================
    // LOGIN STATUS
    // ========================================

    public static boolean isLoggedIn(
            HttpSession session) {

        return getCurrentUser(session) != null;
    }

    // ========================================
    // ROLE CHECK
    // ========================================

    public static boolean hasRole(
            HttpSession session,
            Role role) {

        LoginUser loginUser =
                getCurrentUser(session);

        return loginUser != null
                && loginUser.getRole() == role;
    }

    // ========================================
    // LOGOUT
    // ========================================

    public static void logout(
            HttpSession session) {

        session.invalidate();
    }
}