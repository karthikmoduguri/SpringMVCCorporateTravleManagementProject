package com.crimsonlogic.corporatetravelmanagement.utility.report;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;
import com.crimsonlogic.corporatetravelmanagement.service.booking.BookingService;
import com.crimsonlogic.corporatetravelmanagement.service.employee.EmployeeService;
import com.crimsonlogic.corporatetravelmanagement.service.finance.ExpenseService;
import com.crimsonlogic.corporatetravelmanagement.service.finance.ReimbursementService;
import com.crimsonlogic.corporatetravelmanagement.service.report.ReportService;
import com.crimsonlogic.corporatetravelmanagement.service.report.TravelAnalyticsService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.ApprovalService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.TravelRequestService;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.common.TablePrinter;
import java.util.ArrayList;
import java.util.List;

public class ReportUtility {

    private final ReportService reportService;
    private final TravelAnalyticsService analyticsService;

    private final TravelRequestService travelRequestService;
    private final ExpenseService expenseService;
    private final ReimbursementService reimbursementService;
    private final BookingService bookingService;
    private final ApprovalService approvalService;
    private final EmployeeService employeeService;


    public ReportUtility(
            ReportService reportService,
            TravelAnalyticsService analyticsService,
            TravelRequestService travelRequestService,
            ExpenseService expenseService,
            ReimbursementService reimbursementService,
            BookingService bookingService,
            ApprovalService approvalService,
            EmployeeService employeeService) {

        this.reportService = reportService;
        this.analyticsService = analyticsService;
        this.travelRequestService = travelRequestService;
        this.expenseService = expenseService;
        this.reimbursementService = reimbursementService;
        this.bookingService = bookingService;
        this.approvalService = approvalService;
        this.employeeService = employeeService;
    }


    // =========================================================
    // REPORT & ANALYTICS MENU
    // =========================================================

    public void reportMenu() {

        int choice;

        do {

            System.out.println(
                    "\n========== REPORTS & TRAVEL ANALYTICS =========="
            );

            System.out.println("1. Monthly Travel Report");
            System.out.println("2. Expense Summary");
            System.out.println("3. Travel Summary");
            System.out.println("4. Employee Travel Analytics");
            System.out.println("5. Booking Analytics");
            System.out.println("6. Policy & Reimbursement Analytics");
            System.out.println("0. Back");

            choice = InputUtility.readInt(
                    "Enter choice: "
            );

            switch (choice) {

//                case 1 -> monthlyTravelReport();
//
//                case 2 -> expenseSummary();

//                case 3 -> travelSummary();

//                case 4 -> employeeTravelAnalytics();

//                case 5 -> bookingAnalytics();

//                case 6 -> policyAndReimbursementAnalytics();

                case 0 ->
                        System.out.println(
                                "Returning to Main Menu..."
                        );

                default ->
                        System.out.println(
                                "Invalid choice."
                        );
            }

        } while (choice != 0);
    }


    // =========================================================
    // 1. MONTHLY TRAVEL REPORT
    // =========================================================

//    public void monthlyTravelReport() {
//
//        int month = InputUtility.readInt(
//                "Enter Month (Example: 7 for July): "
//        );
//
//        int year = InputUtility.readInt(
//                "Enter Year (Example: 2026): "
//        );
//
//        if (month < 1 || month > 12) {
//            System.out.println("Invalid month. Enter month between 1 and 12.");
//            return;
//        }
//
//        List<TravelRequest> allRequests =
//                travelRequestService
//                        .getAllTravelRequests()
//                        .stream()
//                        .toList();
//
//        List<TravelRequest> monthlyTrips =
//                allRequests.stream()
//                        .filter(request ->
//                                request.getDepartureDate().getMonthValue() == month)
//                        .filter(request ->
//                                request.getDepartureDate().getYear() == year)
//                        .toList();
//
//        System.out.println("\n--- MONTHLY TRAVEL REPORT ---");
//
//        if (monthlyTrips.isEmpty()) {
//            System.out.println(
//                    "No travel requests found for "
//                            + month + "/" + year
//            );
//            return;
//        }
//
//        List<String[]> rows =
//                monthlyTrips.stream()
//                        .map(request ->
//                                new String[]{
//                                        request.getRequestId(),
//                                        request.getEmployeeId(),
//                                        request.getSource(),
//                                        request.getDestination(),
//                                        request.getDepartureDate().toString(),
//                                        request.getReturnDate().toString(),
//                                        String.valueOf(
//                                                request.getEstimatedCost()),
//                                        request.getStatus().toString()
//                                })
//                        .toList();
//
//        TablePrinter.printTable(
//                "MONTHLY TRAVEL REPORT",
//                new String[]{
//                        "REQUEST ID",
//                        "EMPLOYEE ID",
//                        "SOURCE",
//                        "DESTINATION",
//                        "DEPARTURE",
//                        "RETURN",
//                        "EST. COST",
//                        "STATUS"
//                },
//                rows
//        );
//
//        double totalEstimatedCost =
//                monthlyTrips.stream()
//                        .mapToDouble(TravelRequest::getEstimatedCost)
//                        .sum();
//
//        System.out.println("\nTotal Trips: " + monthlyTrips.size());
//        System.out.println("Total Estimated Cost: " + totalEstimatedCost);
//    }


    // =========================================================
    // 2. EXPENSE SUMMARY
    // =========================================================

//    public void expenseSummary() {
//
//        var expenses =
//                expenseService.getAllExpenses();
//
//
//        System.out.println(
//                "\n--- EXPENSE SUMMARY ---"
//        );
//
//
//        if (expenses.isEmpty()) {
//
//            System.out.println(
//                    "No expenses available."
//            );
//
//            return;
//        }
//
//
//        double totalExpense =
//                analyticsService
//                        .getTotalTravelExpenses(
//                                expenses
//                        );
//
//
//        double averageExpense =
//                expenses.stream()
//                        .mapToDouble(
//                                expense ->
//                                        expense.getAmount()
//                        )
//                        .average()
//                        .orElse(0.0);
//
//
//        System.out.println(
//                "Total Expenses: "
//                        + totalExpense
//        );
//
//        System.out.println(
//                "Average Expense: "
//                        + averageExpense
//        );
//
//
//        analyticsService
//                .getLowestExpense(expenses)
//                .ifPresent(expense ->
//                        System.out.println(
//                                "Lowest Expense: "
//                                        + expense
//                        )
//                );
//
//
//        System.out.println(
//                "\nExpenses By Category:"
//        );
//
//
//        List<String[]> categoryRows =
//                analyticsService
//                        .groupExpensesByCategory(expenses)
//                        .entrySet()
//                        .stream()
//                        .map(entry ->
//                                new String[]{
//                                        entry.getKey(),
//                                        String.valueOf(
//                                                entry.getValue().size())
//                                })
//                        .toList();
//
//        TablePrinter.printTable(
//                "EXPENSES BY CATEGORY",
//                new String[]{
//                        "CATEGORY",
//                        "COUNT"
//                },
//                categoryRows
//        );
//
//
//        System.out.println(
//                "\nExpense Statistics:"
//        );
//
//        System.out.println(
//                analyticsService
//                        .getExpenseStatistics(expenses)
//        );
//    }


    // =========================================================
    // 3. TRAVEL SUMMARY
    // =========================================================

//    public void travelSummary() {
//
//        var requests =
//                new ArrayList<>(
//                        travelRequestService
//                                .getAllTravelRequests()
//                );
//
//
//        System.out.println(
//                "\n--- TRAVEL SUMMARY ---"
//        );
//
//
//        if (requests.isEmpty()) {
//
//            System.out.println(
//                    "No travel requests available."
//            );
//
//            return;
//        }
//
//
//        System.out.println(
//                "Total Travel Requests: "
//                        + requests.size()
//        );
//
//
//        System.out.println(
//                "Approved Requests: "
//                        + analyticsService
//                        .getApprovedRequests(requests)
//                        .size()
//        );
//
//
//        System.out.println(
//                "Cancelled Requests: "
//                        + analyticsService
//                        .getCancelledTrips(requests)
//                        .size()
//        );
//
//
//        System.out.println(
//                "Average Trip Cost: "
//                        + analyticsService
//                        .getAverageTripCost(requests)
//        );
//
//
//        analyticsService
//                .getMostVisitedDestination(requests)
//                .ifPresent(destination ->
//
//                        System.out.println(
//                                "Most Visited Destination: "
//                                        + destination
//                        )
//                );
//
//
//        analyticsService
//                .getEarliestTrip(requests)
//                .ifPresent(trip ->
//
//                        System.out.println(
//                                "Earliest Trip: "
//                                        + trip
//                        )
//                );
//
//
//        System.out.println(
//                "\nDistinct Destinations:"
//        );
//
//        analyticsService
//                .getDistinctDestinations(requests)
//                .forEach(System.out::println);
//
//
//        System.out.println(
//                "\nTop 5 Expensive Trips:"
//        );
//
//        List<String[]> expensiveTripRows =
//                analyticsService
//                        .getTopFiveExpensiveTrips(requests)
//                        .stream()
//                        .map(request ->
//                                new String[]{
//                                        request.getRequestId(),
//                                        request.getEmployeeId(),
//                                        request.getDestination(),
//                                        String.valueOf(
//                                                request.getEstimatedCost()),
//                                        request.getStatus().toString()
//                                })
//                        .toList();
//
//        TablePrinter.printTable(
//                "TOP 5 EXPENSIVE TRIPS",
//                new String[]{
//                        "REQUEST ID",
//                        "EMPLOYEE ID",
//                        "DESTINATION",
//                        "COST",
//                        "STATUS"
//                },
//                expensiveTripRows
//        );
//    }


    // =========================================================
    // 4. EMPLOYEE TRAVEL ANALYTICS
    // =========================================================

//    public void employeeTravelAnalytics() {
//
//        var employees =
//                new ArrayList<>(
//                        employeeService
//                                .getAllEmployees()
//                );
//
//
//        var requests =
//                new ArrayList<>(
//                        travelRequestService
//                                .getAllTravelRequests()
//                );
//
//
//        System.out.println(
//                "\n--- EMPLOYEE TRAVEL ANALYTICS ---"
//        );
//
//
//        if (employees.isEmpty()) {
//
//            System.out.println(
//                    "No employees available."
//            );
//
//            return;
//        }
//
//
//        analyticsService
//                .getFrequentTraveler(requests)
//                .ifPresent(employeeId ->
//
//                        System.out.println(
//                                "Frequent Traveler Employee ID: "
//                                        + employeeId
//                        )
//                );
//
//
//        System.out.println(
//                "\nEmployees Sorted By Travel Cost:"
//        );
//
//        var sortedEmployees =
//                analyticsService
//                        .sortEmployeesByTravelCost(
//                                employees,
//                                requests
//                        );
//
//        List<String[]> employeeRows =
//                sortedEmployees.stream()
//                        .map(employee ->
//                                new String[]{
//                                        employee.getEmployeeId(),
//                                        employee.getEmployeeName(),
//                                        employee.getDesignation(),
//                                        employee.getRole().toString(),
//                                        employee.getDepartment() != null
//                                                ? employee.getDepartment()
//                                                .getDepartmentName()
//                                                : "N/A"
//                                })
//                        .toList();
//
//        TablePrinter.printTable(
//                "EMPLOYEES SORTED BY TRAVEL COST",
//                new String[]{
//                        "EMPLOYEE ID",
//                        "NAME",
//                        "DESIGNATION",
//                        "ROLE",
//                        "DEPARTMENT"
//                },
//                employeeRows
//        );
//
//        System.out.println(
//                "\nTrips Per Employee:"
//        );
//
//
//        List<String[]> tripRows =
//                analyticsService
//                        .countTripsPerEmployee(requests)
//                        .entrySet()
//                        .stream()
//                        .map(entry ->
//                                new String[]{
//                                        entry.getKey(),
//                                        String.valueOf(
//                                                entry.getValue())
//                                })
//                        .toList();
//
//        TablePrinter.printTable(
//                "TRIPS PER EMPLOYEE",
//                new String[]{
//                        "EMPLOYEE ID",
//                        "TRIP COUNT"
//                },
//                tripRows
//        );
//
//
//        System.out.println(
//                "\nEmployees Grouped By Department:"
//        );
//
//
//        analyticsService
//                .groupEmployeesByDepartment(employees)
//                .forEach(
//                        (department, employeeList) ->
//
//                                System.out.println(
//                                        department
//                                                + " -> "
//                                                + employeeList
//                                )
//                );
//
//
//        System.out.println(
//                "\nDepartment Wise Travel Spend:"
//        );
//
//
//        analyticsService
//                .getDepartmentWiseTravelSpend(
//                        employees,
//                        requests
//                )
//                .forEach(
//                        (department, amount) ->
//
//                                System.out.println(
//                                        department
//                                                + " -> "
//                                                + amount
//                                )
//                );
//    }


    // =========================================================
    // 5. BOOKING ANALYTICS
    // =========================================================

//    public void bookingAnalytics() {
//
//        var bookings =
//                bookingService.getAllBookings();
//
//
//        System.out.println(
//                "\n--- BOOKING ANALYTICS ---"
//        );
//
//
//        if (bookings.isEmpty()) {
//
//            System.out.println(
//                    "No bookings available."
//            );
//
//            return;
//        }
//
//
//        System.out.println(
//                "Total Bookings: "
//                        + bookings.size()
//        );
//
//
//        analyticsService
//                .getLatestBooking(bookings)
//                .ifPresent(booking ->
//
//                        System.out.println(
//                                "Latest Booking: "
//                                        + booking
//                        )
//                );
//
//
//        System.out.println(
//                "\nBookings Per Vendor:"
//        );
//
//
//        List<String[]> vendorRows =
//                analyticsService
//                        .countBookingsPerVendor(bookings)
//                        .entrySet()
//                        .stream()
//                        .map(entry ->
//                                new String[]{
//                                        entry.getKey(),
//                                        String.valueOf(
//                                                entry.getValue())
//                                })
//                        .toList();
//
//        TablePrinter.printTable(
//                "BOOKINGS PER VENDOR",
//                new String[]{
//                        "VENDOR ID",
//                        "BOOKING COUNT"
//                },
//                vendorRows
//        );
//
//
//        System.out.println(
//                "\nDistinct Airlines:"
//        );
//
//
//        analyticsService
//                .getDistinctAirlines(bookings)
//                .forEach(System.out::println);
//    }


    // =========================================================
    // 6. POLICY + REIMBURSEMENT + APPROVAL ANALYTICS
    // =========================================================

//    public void policyAndReimbursementAnalytics() {
//
//        var requests =
//                new ArrayList<>(
//                        travelRequestService
//                                .getAllTravelRequests()
//                );
//
//
//        var reimbursements =
//                reimbursementService
//                        .getAllReimbursements();
//
//
//        var pendingApprovals =
//                approvalService
//                        .getPendingApprovals();
//
//
//        System.out.println(
//                "\n--- POLICY & REIMBURSEMENT ANALYTICS ---"
//        );
//
//
//        System.out.println(
//                "\nPolicy Violations:"
//        );
//
//
//        var violations =
//                analyticsService
//                        .findPolicyViolations(requests);
//
//
//        if (violations.isEmpty()) {
//
//            System.out.println(
//                    "No policy violations."
//            );
//
//        } else {
//
//            List<String[]> violationRows =
//                    violations.stream()
//                            .map(request ->
//                                    new String[]{
//                                            request.getRequestId(),
//                                            request.getEmployeeId(),
//                                            request.getDestination(),
//                                            String.valueOf(
//                                                    request.getEstimatedCost()),
//                                            request.getStatus().toString()
//                                    })
//                            .toList();
//
//            TablePrinter.printTable(
//                    "POLICY VIOLATIONS",
//                    new String[]{
//                            "REQUEST ID",
//                            "EMPLOYEE ID",
//                            "DESTINATION",
//                            "EST. COST",
//                            "STATUS"
//                    },
//                    violationRows
//            );
//        }
//
//
//        System.out.println(
//                "\nOverdue Reimbursements:"
//        );
//
//
//        var overdue =
//                analyticsService
//                        .findOverdueReimbursements(
//                                reimbursements
//                        );
//
//
//        if (overdue.isEmpty()) {
//
//            System.out.println(
//                    "No overdue reimbursements."
//            );
//
//        } else {
//
//            List<String[]> overdueRows =
//                    overdue.stream()
//                            .map(reimbursement ->
//                                    new String[]{
//                                            reimbursement.getReimbursementId(),
//                                            reimbursement.getExpenseId(),
//                                            reimbursement.getEmployeeId(),
//                                            String.valueOf(
//                                                    reimbursement.getClaimedAmount()),
//                                            String.valueOf(
//                                                    reimbursement.getDueDate()),
//                                            reimbursement.getStatus().toString()
//                                    })
//                            .toList();
//
//            TablePrinter.printTable(
//                    "OVERDUE REIMBURSEMENTS",
//                    new String[]{
//                            "REIMBURSEMENT ID",
//                            "EXPENSE ID",
//                            "EMPLOYEE ID",
//                            "CLAIMED",
//                            "DUE DATE",
//                            "STATUS"
//                    },
//                    overdueRows
//            );
//        }
//
//
//        System.out.println(
//                "\nTotal Reimbursement Amount: "
//                        + analyticsService
//                        .getTotalReimbursements(
//                                reimbursements
//                        )
//        );
//
//
//        analyticsService
//                .getHighestReimbursement(
//                        reimbursements
//                )
//                .ifPresent(reimbursement ->
//
//                        System.out.println(
//                                "Highest Reimbursement: "
//                                        + reimbursement
//                        )
//                );
//
//
//        System.out.println(
//                "Pending Approvals: "
//                        + pendingApprovals.size()
//        );
//
//
//        System.out.println(
//                "Any Pending Approval? "
//                        + analyticsService
//                        .hasPendingApprovals(
//                                pendingApprovals
//                        )
//        );
//    }
}