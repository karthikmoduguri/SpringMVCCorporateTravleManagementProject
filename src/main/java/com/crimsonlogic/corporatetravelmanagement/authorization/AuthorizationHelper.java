package com.crimsonlogic.corporatetravelmanagement.authorization;

import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.mapper.UserMapper;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.SessionManager;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Reimbursement;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;

import javax.servlet.http.HttpSession;
import java.util.List;

public final class AuthorizationHelper {

    private AuthorizationHelper() {

    }

    // =====================================================
    // TRAVEL REQUEST
    // =====================================================

    public static boolean canAccessTravelRequest(
            TravelRequest request,
            UserMapper userMapper) {

        if (request == null) {
            return false;
        }

        // ===========================
        // ADMIN
        // ===========================

        if (SessionManager.isAdmin()) {
            return true;
        }

        // ===========================
        // EMPLOYEE
        // ===========================

        if (SessionManager.isEmployee()) {

            return request.getEmployeeId()
                    .equalsIgnoreCase(
                            SessionManager
                                    .getCurrentUser()
                                    .getUserId());
        }

        // ===========================
        // MANAGER
        // ===========================

        if (SessionManager.isManager()) {

            List<String> employees =
                    userMapper.getEmployeesByManager(
                            SessionManager
                                    .getCurrentUser()
                                    .getUserId());

            return employees.contains(
                    request.getEmployeeId());
        }

        return false;
    }


    public static boolean canAccessTravelRequest(
            TravelRequest request,
            UserMapper userMapper,
            HttpSession session) {

        if (request == null ||
                session == null) {

            return false;
        }

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(
                        session
                );

        if (loginUser == null) {
            return false;
        }

        // ADMIN
        if (loginUser.getRole() == Role.ADMIN) {
            return true;
        }

        // EMPLOYEE
        if (loginUser.getRole() == Role.EMPLOYEE) {

            return request.getEmployeeId()
                    .equalsIgnoreCase(
                            loginUser.getUserId()
                    );
        }

        // MANAGER
        if (loginUser.getRole() == Role.MANAGER) {

            List<String> employees =
                    userMapper.getEmployeesByManager(
                            loginUser.getUserId()
                    );

            return employees.contains(
                    request.getEmployeeId()
            );
        }

        return false;
    }

    // =====================================================
    // EMPLOYEE
    // =====================================================

    public static void authorizeEmployee(
            Employee employee,
            UserMapper userMapper) {

        if (employee == null) {

            throw new AuthorizationException(
                    "Employee not found.");
        }

        if (SessionManager.isAdmin()) {
            return;
        }

        if (SessionManager.isEmployee()) {

            if (employee.getUserId()
                    .equalsIgnoreCase(
                            SessionManager
                                    .getCurrentUser()
                                    .getUserId())) {

                return;
            }
        }

        if (SessionManager.isManager()) {

            List<String> employees =
                    userMapper.getEmployeesByManager(
                            SessionManager
                                    .getCurrentUser()
                                    .getUserId());

            if (employees.contains(
                    employee.getUserId())) {

                return;
            }
        }

        throw new AuthorizationException(
                "Access Denied.");
    }

    // =====================================================
    // BOOKING
    // =====================================================

    public static boolean canAccessBooking(
            Booking booking,
            UserMapper userMapper,
            String employeeId) {

        if (booking == null) {
            return false;
        }

        // ===========================
        // ADMIN
        // ===========================

        if (SessionManager.isAdmin()) {
            return true;
        }

        // ===========================
        // EMPLOYEE
        // ===========================

        if (SessionManager.isEmployee()) {

            return employeeId.equalsIgnoreCase(
                    SessionManager
                            .getCurrentUser()
                            .getUserId()
            );
        }

        // ===========================
        // MANAGER
        // ===========================

        if (SessionManager.isManager()) {

            List<String> employees =
                    userMapper.getEmployeesByManager(
                            SessionManager
                                    .getCurrentUser()
                                    .getUserId()
                    );

            return employees.contains(employeeId);
        }

        return false;
    }

    // =====================================================
    // EXPENSE
    // =====================================================

    public static boolean canAccessExpense(
            Expense expense,
            UserMapper userMapper) {

        if (expense == null) {
            return false;
        }

        if (SessionManager.isAdmin()) {
            return true;
        }

        if (SessionManager.isEmployee()) {

            return expense.getEmployeeId()
                    .equalsIgnoreCase(
                            SessionManager
                                    .getCurrentUser()
                                    .getUserId());
        }

        if (SessionManager.isManager()) {

            List<String> employees =
                    userMapper.getEmployeesByManager(
                            SessionManager
                                    .getCurrentUser()
                                    .getUserId());

            return employees.contains(
                    expense.getEmployeeId());
        }

        return false;
    }



    // =====================================================
// EXPENSE - WEB SESSION BASED
// =====================================================

    public static boolean canAccessExpense(
            Expense expense,
            UserMapper userMapper,
            HttpSession session) {

        if (expense == null ||
                session == null) {

            return false;
        }

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(
                        session
                );

        if (loginUser == null) {
            return false;
        }

        // ===========================
        // ADMIN
        // ===========================

        if (loginUser.getRole() == Role.ADMIN) {
            return true;
        }

        // ===========================
        // EMPLOYEE
        // ===========================

        if (loginUser.getRole() == Role.EMPLOYEE) {

            return expense.getEmployeeId()
                    .equalsIgnoreCase(
                            loginUser.getUserId()
                    );
        }

        // ===========================
        // MANAGER
        // ===========================

        if (loginUser.getRole() == Role.MANAGER) {

            List<String> employees =
                    userMapper.getEmployeesByManager(
                            loginUser.getUserId()
                    );

            return employees != null
                    && employees.contains(
                    expense.getEmployeeId()
            );
        }

        return false;
    }
    // =====================================================
    // REIMBURSEMENT
    // =====================================================

    public static boolean canAccessReimbursement(
            Reimbursement reimbursement,
            UserMapper userMapper) {

        if (reimbursement == null) {
            return false;
        }

        // ===========================
        // ADMIN
        // ===========================

        if (SessionManager.isAdmin()) {
            return true;
        }

        // ===========================
        // EMPLOYEE
        // ===========================

        if (SessionManager.isEmployee()) {

            return reimbursement.getEmployeeId()
                    .equalsIgnoreCase(
                            SessionManager
                                    .getCurrentUser()
                                    .getUserId()
                    );
        }

        // ===========================
        // MANAGER
        // ===========================

        if (SessionManager.isManager()) {

            List<String> employees =
                    userMapper.getEmployeesByManager(
                            SessionManager
                                    .getCurrentUser()
                                    .getUserId());

            return employees.contains(
                    reimbursement.getEmployeeId());
        }

        return false;
    }


    // =====================================================
// REIMBURSEMENT - WEB SESSION BASED
// =====================================================

    public static boolean canAccessReimbursement(
            Reimbursement reimbursement,
            UserMapper userMapper,
            HttpSession session) {

        if (reimbursement == null ||
                session == null) {

            return false;
        }

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(
                        session
                );

        if (loginUser == null) {
            return false;
        }

        // ===========================
        // ADMIN
        // ===========================

        if (loginUser.getRole() == Role.ADMIN) {
            return true;
        }

        // ===========================
        // EMPLOYEE
        // ===========================

        if (loginUser.getRole() == Role.EMPLOYEE) {

            return reimbursement.getEmployeeId()
                    .equalsIgnoreCase(
                            loginUser.getUserId()
                    );
        }

        // ===========================
        // MANAGER
        // ===========================

        if (loginUser.getRole() == Role.MANAGER) {

            List<String> employees =
                    userMapper.getEmployeesByManager(
                            loginUser.getUserId()
                    );

            return employees != null
                    && employees.contains(
                    reimbursement.getEmployeeId()
            );
        }

        return false;
    }
}