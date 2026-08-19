package com.crimsonlogic.corporatetravelmanagement.authorization;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.SessionManager;

public final class RolePermissionHelper {

    private RolePermissionHelper() {
    }

    // ======================================================
    // ADMIN
    // ======================================================

    public static void requireAdmin() {

        if (!SessionManager.isAdmin()) {

            throw new AuthorizationException(
                    "Only Admin can perform this operation."
            );
        }
    }

    // ======================================================
    // MANAGER
    // ======================================================

    public static void requireManager() {

        if (!SessionManager.isManager()) {

            throw new AuthorizationException(
                    "Only Manager can perform this operation."
            );
        }
    }

    // ======================================================
    // EMPLOYEE
    // ======================================================

    public static void requireEmployee() {

        if (!SessionManager.isEmployee()) {

            throw new AuthorizationException(
                    "Only Employee can perform this operation."
            );
        }
    }

    // ======================================================
    // MANAGER OR ADMIN
    // ======================================================

    public static void requireManagerOrAdmin() {

        if (SessionManager.isManager()
                || SessionManager.isAdmin()) {

            return;
        }

        throw new AuthorizationException(
                "Only Manager/Admin can perform this operation."
        );
    }

    // ======================================================
    // EMPLOYEE OR ADMIN
    // ======================================================

    public static void requireEmployeeOrAdmin() {

        if (SessionManager.isEmployee()
                || SessionManager.isAdmin()) {

            return;
        }

        throw new AuthorizationException(
                "Only Employee/Admin can perform this operation."
        );
    }

    // ======================================================
    // AUTHENTICATED USER
    // ======================================================

    public static void requireLoggedIn() {

        if (!SessionManager.isLoggedIn()) {

            throw new AuthorizationException(
                    "Please login first."
            );
        }
    }
}