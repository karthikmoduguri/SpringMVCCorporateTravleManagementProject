package com.crimsonlogic.corporatetravelmanagement.authorization;

import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;

import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;

public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler)
            throws Exception {

        // ----------------------------------------
        // Only process controller methods
        // ----------------------------------------

        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return true;
        }

        // ----------------------------------------
        // Get @RequireRole
        // ----------------------------------------

        RequireRole requireRole =
                handlerMethod.getMethodAnnotation(
                        RequireRole.class
                );

        // No role restriction
        // → allow request
        if (requireRole == null) {
            return true;
        }

        // ----------------------------------------
        // Get current logged-in user
        // ----------------------------------------

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(
                        request.getSession(false)
                );

        // ----------------------------------------
        // Not logged in
        // ----------------------------------------

        if (loginUser == null) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/auth/login"
            );

            return false;
        }

        // ----------------------------------------
        // Check role
        // ----------------------------------------

        boolean allowed =
                Arrays.asList(
                        requireRole.value()
                ).contains(
                        loginUser.getRole()
                );

        if (!allowed) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/access-denied"
            );

            return false;
        }

        return true;
    }
}