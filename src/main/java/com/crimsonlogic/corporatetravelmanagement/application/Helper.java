package com.crimsonlogic.corporatetravelmanagement.application;

import com.crimsonlogic.corporatetravelmanagement.service.booking.BookingService;
import com.crimsonlogic.corporatetravelmanagement.service.employee.DepartmentService;
import com.crimsonlogic.corporatetravelmanagement.service.employee.EmployeeService;
import com.crimsonlogic.corporatetravelmanagement.service.finance.ExpenseService;
import com.crimsonlogic.corporatetravelmanagement.service.finance.ReimbursementService;
import com.crimsonlogic.corporatetravelmanagement.service.policy.TravelPolicyService;
import com.crimsonlogic.corporatetravelmanagement.service.report.ReportService;
import com.crimsonlogic.corporatetravelmanagement.service.report.TravelAnalyticsService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.ApprovalService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.ItineraryService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.TravelRequestService;

import com.crimsonlogic.corporatetravelmanagement.utility.booking.BookingUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.employee.EmployeeUtility;

import com.crimsonlogic.corporatetravelmanagement.utility.report.ReportUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.travel.TravelUtility;

import com.crimsonlogic.corporatetravelmanagement.configuration.MyBatisUtil;

import org.apache.ibatis.session.SqlSessionFactory;
import com.crimsonlogic.corporatetravelmanagement.service.authentication.AuthenticationService;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.LoginUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.RoleMenu;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.RoleMenu;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.AdminMenu;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.ManagerMenu;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.EmployeeMenu;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.RoleMenuDispatcher;
public class Helper {

    public void helperMethod() {

        // ============================================
        // MyBatis
        // ============================================

        SqlSessionFactory sqlSessionFactory =
                MyBatisUtil.getSqlSessionFactory();

        // ============================================
        // SERVICE OBJECTS
        // ============================================
//
//        EmployeeService employeeService =
//                new EmployeeService(sqlSessionFactory);

//        DepartmentService departmentService =
//                new DepartmentService(sqlSessionFactory);

//        TravelRequestService travelRequestService =
//                new TravelRequestService(sqlSessionFactory);

//        ApprovalService approvalService =
//                new ApprovalService(sqlSessionFactory);

        TravelPolicyService travelPolicyService =
                new TravelPolicyService();

//        BookingService bookingService =
//                new BookingService(sqlSessionFactory);
//
//        ItineraryService itineraryService =
//                new ItineraryService(sqlSessionFactory);

//        ExpenseService expenseService =
//                new ExpenseService(sqlSessionFactory);
//
//        ReimbursementService reimbursementService =
//                new ReimbursementService(sqlSessionFactory);

        ReportService reportService =
                new ReportService();

        TravelAnalyticsService travelAnalyticsService =
                new TravelAnalyticsService();
//        AuthenticationService authenticationService =
//                new AuthenticationService(sqlSessionFactory);
        // ============================================
        // UTILITY OBJECTS
        // ============================================

//        EmployeeUtility employeeUtility =
//                new EmployeeUtility(
//                        employeeService,
//                        departmentService
//                );

//        TravelUtility travelUtility =
//                new TravelUtility(
//                        travelRequestService,
//                        approvalService,
//                        travelPolicyService,
//                        employeeService
//                );

//        BookingUtility bookingUtility =
//                new BookingUtility(
//                        bookingService,
//                        travelRequestService,
//                        itineraryService
//                );

//        FinanceUtility financeUtility =
//                new FinanceUtility(
//                        expenseService,
//                        reimbursementService
//                );

//        ReportUtility reportUtility =
//                new ReportUtility(
//                        reportService,
//                        travelAnalyticsService,
//                        travelRequestService,
//                        expenseService,
//                        reimbursementService,
//                        bookingService,
//                        approvalService,
//                        employeeService
//                );
//        LoginUtility loginUtility =
//                new LoginUtility(authenticationService);

//
//        AdminMenu adminMenu =
//                new AdminMenu(
//                        employeeUtility,
//                        travelUtility,
//                        bookingUtility,
//                        financeUtility,
//                        reportUtility
//                );

//        ManagerMenu managerMenu =
//                new ManagerMenu(
//                        travelUtility,
//                        bookingUtility,
//                        reportUtility
//                );

//        EmployeeMenu employeeMenu =
//                new EmployeeMenu(
//                        travelUtility,
//                        bookingUtility,
//                        financeUtility
//                );
////
//        RoleMenuDispatcher dispatcher =
//                new RoleMenuDispatcher(
//                        adminMenu,
//                        managerMenu,
//                        employeeMenu
//                );
        // ============================================
        // MAIN MENU
        // ============================================


//        while (true) {
//
//            LoginUser loginUser =
//                    loginUtility.loginMenu();
//
//            if (loginUser == null) {
//
//                continue;
//            }
//
////            dispatcher.openMenu();
//
//            loginUtility.logout();
//        }
    }
}