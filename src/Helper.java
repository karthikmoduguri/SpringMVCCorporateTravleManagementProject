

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
import com.crimsonlogic.corporatetravelmanagement.utility.finance.FinanceUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.report.ReportUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.travel.TravelUtility;


public class Helper {

    public void helperMethod() {

        // =====================================================
        // SERVICE OBJECTS
        // =====================================================

        EmployeeService employeeService =
                new EmployeeService();

        DepartmentService departmentService =
                new DepartmentService();


        TravelRequestService travelRequestService =
                new TravelRequestService();

        ApprovalService approvalService =
                new ApprovalService();

        TravelPolicyService travelPolicyService =
                new TravelPolicyService();


        BookingService bookingService =
                new BookingService();

        ItineraryService itineraryService =
                new ItineraryService();


        ExpenseService expenseService =
                new ExpenseService();

        ReimbursementService reimbursementService =
                new ReimbursementService();


        ReportService reportService =
                new ReportService();

        TravelAnalyticsService travelAnalyticsService =
                new TravelAnalyticsService();


        // =====================================================
        // UTILITY OBJECTS
        // =====================================================

        EmployeeUtility employeeUtility =
                new EmployeeUtility(
                        employeeService,
                        departmentService
                );


        TravelUtility travelUtility =
                new TravelUtility(
                        travelRequestService,
                        approvalService,
                        travelPolicyService,
                        employeeService
                );


        BookingUtility bookingUtility =
                new BookingUtility(
                        bookingService,
                        travelRequestService,
                        itineraryService
                );


        FinanceUtility financeUtility =
                new FinanceUtility(
                        expenseService,
                        reimbursementService
                );


        ReportUtility reportUtility =
                new ReportUtility(
                        reportService,
                        travelAnalyticsService,
                        travelRequestService,
                        expenseService,
                        reimbursementService,
                        bookingService,
                        approvalService,
                        employeeService
                );


        // =====================================================
        // MAIN MENU
        // =====================================================

        int choice;

        do {

            System.out.println(
                    "\n=========================================="
            );

            System.out.println(
                    "   CORPORATE TRAVEL MANAGEMENT SYSTEM"
            );

            System.out.println(
                    "=========================================="
            );

            System.out.println("1. Employee Management");
            System.out.println("2. Travel Management");
            System.out.println("3. Booking Management");
            System.out.println("4. Expense & Reimbursement");
            System.out.println("5. Reports & Analytics");
            System.out.println("0. Exit");

            System.out.println(
                    "=========================================="
            );


            choice = InputUtility.readInt(
                    "Enter your choice: "
            );


            switch (choice) {

                case 1 ->
                        employeeUtility.employeeMenu();

                case 2 ->
                        travelUtility.travelMenu();

                case 3 ->
                        bookingUtility.bookingMenu();

                case 4 ->
                        financeUtility.financeMenu();

                case 5 ->
                        reportUtility.reportMenu();

                case 0 ->
                        System.out.println(
                                "\nThank you for using " +
                                        "Corporate Travel Management System."
                        );

                default ->
                        System.out.println(
                                "Invalid choice. Please try again."
                        );
            }

        } while (choice != 0);
    }
}