package com.crimsonlogic.corporatetravelmanagement.utility.travel;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.SessionManager;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.policy.TravelPolicy;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Approval;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;
import com.crimsonlogic.corporatetravelmanagement.service.employee.EmployeeService;
import com.crimsonlogic.corporatetravelmanagement.service.policy.TravelPolicyService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.ApprovalService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.TravelRequestService;
import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import com.crimsonlogic.corporatetravelmanagement.enums.TravelRequestStatus;
import com.crimsonlogic.corporatetravelmanagement.utility.common.TablePrinter;
import com.crimsonlogic.corporatetravelmanagement.utility.common.PaginationUtility;
public class TravelUtility {

    private final TravelRequestService travelRequestService;
    private final ApprovalService approvalService;
    private final TravelPolicyService travelPolicyService;
    private final EmployeeService employeeService;

    public TravelUtility(
            TravelRequestService travelRequestService,
            ApprovalService approvalService,
            TravelPolicyService travelPolicyService,
            EmployeeService employeeService) {

        this.travelRequestService = travelRequestService;
        this.approvalService = approvalService;
        this.travelPolicyService = travelPolicyService;
        this.employeeService = employeeService;
    }

//
//    public void travelMenu() {
//
//        int choice;
//
//        do {
//
//            System.out.println(
//                    "\n========== TRAVEL MANAGEMENT =========="
//            );
//
//            System.out.println("1. Create Travel Request");
//            System.out.println("2. Search Travel Request");
//            System.out.println("3. View All Travel Requests");
//            System.out.println("4. View Travel History");
//            System.out.println("5. Submit For Approval");
//            System.out.println("6. View Pending Approvals");
//            System.out.println("7. Approve / Reject Travel Request");
//            System.out.println("8. Cancel Travel");
//            System.out.println("0. Back");
//
//
//            choice =
//                    InputUtility.readInt(
//                            "Enter choice: "
//                    );
//
//
//            switch (choice) {
//
//                case 1 -> createTravelRequest();
//
//                case 2 -> searchTravelRequest();
//
//                case 3 -> viewAllTravelRequests();
//
//                case 4 -> viewTravelHistory();
//
//                case 5 -> submitForApproval();
//
//                case 6 -> viewPendingApprovals();
//
//                case 7 -> processApproval();
//
//                case 8 -> cancelTravel();
//
//                case 0 ->
//                        System.out.println(
//                                "Returning to Main Menu..."
//                        );
//
//                default ->
//                        System.out.println(
//                                "Invalid choice."
//                        );
//            }
//
//        } while (choice != 0);
//    }
//
//
//    // =========================================================
//    // CREATE TRAVEL REQUEST
//    // =========================================================
//
//    private void createTravelRequest() {
//
//        try {
//
//            String requestId =
//                    IdGenerator.generateTravelRequestId();
//
//            System.out.println(
//                    "Generated Travel Request ID : "
//                            + requestId
//            );
//
//
//            String employeeId;
//
//            if (SessionManager.isEmployee()) {
//
//                employeeId =
//                        SessionManager
//                                .getCurrentUser()
//                                .getUserId();
//
//            } else {
//
//                employeeId =
//                        InputUtility.readString(
//                                "Enter Employee ID: "
//                        ).toUpperCase();
//            }
//
//
//            if (!ValidationUtility.isValidId(requestId)) {
//
//                System.out.println(
//                        "Invalid Request ID. Example: TR001"
//                );
//
//                return;
//            }
//
//
//            Optional<Employee> optionalEmployee =
//                    employeeService
//                            .searchEmployeeById(employeeId);
//
//
//            if (optionalEmployee.isEmpty()) {
//
//                System.out.println(
//                        "Employee not found."
//                );
//
//                return;
//            }
//
//
//            String source =
//                    InputUtility.readString(
//                            "Enter Source (Example: Hyderabad): "
//                    );
//
//
//            String destination =
//                    InputUtility.readString(
//                            "Enter Destination (Example: Bengaluru): "
//                    );
//
//
//            String purpose =
//                    InputUtility.readString(
//                            "Enter Purpose (Example: Client Meeting): "
//                    );
//
//
//            LocalDate departureDate =
//                    InputUtility.readDate(
//                            "Enter Departure Date"
//                    );
//
//
//            LocalDate returnDate =
//                    InputUtility.readDate(
//                            "Enter Return Date"
//                    );
//
//
//            double estimatedCost =
//                    InputUtility.readDouble(
//                            "Enter Estimated Cost (Example: 15000): "
//                    );
//
//
//            int priority =
//                    InputUtility.readInt(
//                            "Enter Priority (1-High, 2-Medium, 3-Low): "
//                    );
//
//
//            if (!ValidationUtility
//                    .isValidTravelDates(
//                            departureDate,
//                            returnDate)) {
//
//                System.out.println(
//                        "Invalid travel dates."
//                );
//
//                return;
//            }
//
//
//            if (!ValidationUtility
//                    .isValidAmount(estimatedCost)) {
//
//                System.out.println(
//                        "Estimated cost must be greater than zero."
//                );
//
//                return;
//            }
//
//
//            if (priority < 1 || priority > 3) {
//
//                System.out.println(
//                        "Priority must be 1, 2 or 3."
//                );
//
//                return;
//            }
//
//
//            TravelRequest request =
//                    new TravelRequest(
//                            requestId,
//                            employeeId,
//                            source,
//                            destination,
//                            purpose,
//                            LocalDate.now(),
//                            departureDate,
//                            returnDate,
//                            estimatedCost,
//                            priority
//                    );
//
//
//            Employee employee =
//                    optionalEmployee.get();
//
//
//            /*
//             * Simple policy:
//             * employee department travel budget
//             * becomes maximum allowed trip budget.
//             */
//            TravelPolicy policy =
//                    new TravelPolicy(
//                            "POL001",
//                            "Department Travel Policy",
//                            employee.getDepartment()
//                                    .getDepartmentId(),
//                            employee.getDepartment()
//                                    .getTravelBudget(),
//                            true
//                    );
//
//
//            try {
//
//                travelPolicyService
//                        .validateTravelRequest(
//                                request,
//                                policy
//                        );
//
//                System.out.println(
//                        "Policy Check: VALID"
//                );
//
//            } catch (Exception e) {
//
//                request.setPolicyViolated(true);
//
//                System.out.println(
//                        "Policy Check: VIOLATED - "
//                                + e.getMessage()
//                );
//            }
//
//
//            travelRequestService
//                    .createTravelRequest(request);
//
//
//            System.out.println(
//                    "Travel request created successfully."
//            );
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Error: " + e.getMessage()
//            );
//        }
//    }
//
//
//    // =========================================================
//    // SEARCH
//    // =========================================================
//
//    private void searchTravelRequest() {
//
//        String requestId =
//                InputUtility.readString(
//                        "Enter Request ID : "
//                ).toUpperCase();
//
//
//            TravelRequest request =
//                    travelRequestService
//                            .searchRequestById(requestId)
//                            .orElse(null);
//
//            if (request == null) {
//
//                System.out.println(
//                        "Travel Request not found."
//                );
//
//                return;
//            }
//
//            System.out.println(request);
//
//
//    }
//
//
//    // =========================================================
//    // VIEW ALL
//    // =========================================================
//
//    private void viewAllTravelRequests() {
//
//        System.out.println(
//                "\n--- TRAVEL REQUESTS ---"
//        );
//
//        Collection<TravelRequest> requests;
//
//        if (SessionManager.isAdmin() ||
//                SessionManager.isManager()) {
//
//            requests =
//                    travelRequestService
//                            .getAllTravelRequests();
//
//        } else {
//
//            requests =
//                    travelRequestService
//                            .getMyTravelRequests();
//        }
//
//        if (requests == null ||
//                requests.isEmpty()) {
//
//            System.out.println(
//                    "No travel requests available."
//            );
//
//            return;
//        }
//
//        List<TravelRequest> requestList =
//                requests.stream().toList();
//
//        int pageSize =
//                InputUtility.readInt(
//                        "Enter page size: "
//                );
//
//        if (pageSize <= 0) {
//
//            System.out.println(
//                    "Page size must be greater than zero."
//            );
//
//            return;
//        }
//
//        int totalPages =
//                PaginationUtility.getTotalPages(
//                        requestList.size(),
//                        pageSize
//                );
//
//        int currentPage = 1;
//
//        while (true) {
//
//            List<TravelRequest> page =
//                    PaginationUtility.getPage(
//                            requestList,
//                            currentPage,
//                            pageSize
//                    );
//
//            List<String[]> rows =
//                    page.stream()
//                            .map(request ->
//                                    new String[]{
//                                            request.getRequestId(),
//                                            request.getEmployeeId(),
//                                            request.getSource(),
//                                            request.getDestination(),
//                                            request.getPurpose(),
//                                            String.valueOf(
//                                                    request.getDepartureDate()),
//                                            String.valueOf(
//                                                    request.getReturnDate()),
//                                            String.valueOf(
//                                                    request.getEstimatedCost()),
//                                            String.valueOf(
//                                                    request.getPriority()),
//                                            request.getStatus() != null
//                                                    ? request.getStatus().name()
//                                                    : "",
//                                            request.isPolicyViolated()
//                                                    ? "YES"
//                                                    : "NO"
//                                    })
//                            .toList();
//
//            TablePrinter.printTable(
//                    "TRAVEL REQUESTS",
//                    new String[]{
//                            "REQUEST ID",
//                            "EMPLOYEE",
//                            "SOURCE",
//                            "DESTINATION",
//                            "PURPOSE",
//                            "DEPARTURE",
//                            "RETURN",
//                            "COST",
//                            "PRIORITY",
//                            "STATUS",
//                            "POLICY"
//                    },
//                    rows
//            );
//
//            TablePrinter.printPageInfo(
//                    currentPage,
//                    totalPages
//            );
//
//            System.out.println();
//            System.out.println("1. Next Page");
//            System.out.println("2. Previous Page");
//            System.out.println("0. Back");
//
//            int choice =
//                    InputUtility.readInt(
//                            "Enter choice: "
//                    );
//
//            if (choice == 1) {
//
//                if (currentPage < totalPages) {
//
//                    currentPage++;
//
//                } else {
//
//                    System.out.println(
//                            "Already on the last page."
//                    );
//                }
//
//            } else if (choice == 2) {
//
//                if (currentPage > 1) {
//
//                    currentPage--;
//
//                } else {
//
//                    System.out.println(
//                            "Already on the first page."
//                    );
//                }
//
//            } else if (choice == 0) {
//
//                break;
//
//            } else {
//
//                System.out.println(
//                        "Invalid choice."
//                );
//            }
//        }
//    }
//
//
//    // =========================================================
//    // HISTORY
//    // =========================================================
//
//    private void viewTravelHistory() {
//
//        String employeeId =
//                InputUtility.readString(
//                        "Enter Employee ID (Example: EMP001): "
//                ).toUpperCase();
//
//        try {
//
//            List<TravelRequest> history =
//                    travelRequestService
//                            .getTravelHistory(employeeId);
//
//            if (history.isEmpty()) {
//
//                System.out.println(
//                        "No travel history found."
//                );
//
//                return;
//            }
//
//            int pageSize =
//                    InputUtility.readInt(
//                            "Enter page size: "
//                    );
//
//            if (pageSize <= 0) {
//
//                System.out.println(
//                        "Page size must be greater than zero."
//                );
//
//                return;
//            }
//
//            int totalPages =
//                    PaginationUtility.getTotalPages(
//                            history.size(),
//                            pageSize
//                    );
//
//            int currentPage = 1;
//
//            while (true) {
//
//                List<TravelRequest> page =
//                        PaginationUtility.getPage(
//                                history,
//                                currentPage,
//                                pageSize
//                        );
//
//                List<String[]> rows =
//                        page.stream()
//                                .map(request ->
//                                        new String[]{
//                                                request.getRequestId(),
//                                                request.getSource(),
//                                                request.getDestination(),
//                                                request.getPurpose(),
//                                                String.valueOf(
//                                                        request.getDepartureDate()),
//                                                String.valueOf(
//                                                        request.getReturnDate()),
//                                                String.valueOf(
//                                                        request.getEstimatedCost()),
//                                                request.getStatus() != null
//                                                        ? request.getStatus().name()
//                                                        : ""
//                                        })
//                                .toList();
//
//                TablePrinter.printTable(
//                        "TRAVEL HISTORY",
//                        new String[]{
//                                "REQUEST ID",
//                                "SOURCE",
//                                "DESTINATION",
//                                "PURPOSE",
//                                "DEPARTURE",
//                                "RETURN",
//                                "COST",
//                                "STATUS"
//                        },
//                        rows
//                );
//
//                TablePrinter.printPageInfo(
//                        currentPage,
//                        totalPages
//                );
//
//                System.out.println();
//                System.out.println("1. Next Page");
//                System.out.println("2. Previous Page");
//                System.out.println("0. Back");
//
//                int choice =
//                        InputUtility.readInt(
//                                "Enter choice: "
//                        );
//
//                if (choice == 1) {
//
//                    if (currentPage < totalPages) {
//                        currentPage++;
//                    } else {
//                        System.out.println(
//                                "Already on the last page."
//                        );
//                    }
//
//                } else if (choice == 2) {
//
//                    if (currentPage > 1) {
//                        currentPage--;
//                    } else {
//                        System.out.println(
//                                "Already on the first page."
//                        );
//                    }
//
//                } else if (choice == 0) {
//
//                    break;
//
//                } else {
//
//                    System.out.println(
//                            "Invalid choice."
//                    );
//                }
//            }
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Error: " + e.getMessage()
//            );
//        }
//    }
//
//
//    // =========================================================
//    // SUBMIT APPROVAL
//    // =========================================================
//
//    // =========================================================
//// SUBMIT FOR APPROVAL
//// =========================================================
//
//    private void submitForApproval() {
//
//        try {
//
//            // =====================================================
//            // APPROVAL ID - AUTO GENERATED
//            // =====================================================
//
//            String approvalId =
//                    IdGenerator.generateApprovalId();
//
//            System.out.println(
//                    "Generated Approval ID : "
//                            + approvalId
//            );
//
//
//            // =====================================================
//            // REQUEST ID
//            // =====================================================
//
//            String requestId =
//                    InputUtility.readString(
//                            "Enter Request ID: "
//                    ).toUpperCase();
//
//
//            // =====================================================
//            // FIND TRAVEL REQUEST
//            // =====================================================
//
//            Optional<TravelRequest> optionalRequest =
//                    travelRequestService
//                            .searchRequestById(requestId);
//
//
//            if (optionalRequest.isEmpty()) {
//
//                System.out.println(
//                        "Travel request not found."
//                );
//
//                return;
//            }
//
//
//            TravelRequest request =
//                    optionalRequest.get();
//
//
//            // =====================================================
//            // CHECK REQUEST STATUS
//            // =====================================================
//
//            if (request.getStatus()
//                    != TravelRequestStatus.PENDING) {
//
//                System.out.println(
//                        "Only pending requests can be submitted."
//                );
//
//                return;
//            }
//
//
//            // =====================================================
//            // FIND EMPLOYEE WHO OWNS REQUEST
//            // =====================================================
//
//            Optional<Employee> optionalEmployee =
//                    employeeService
//                            .searchEmployeeById(
//                                    request.getEmployeeId()
//                            );
//
//
//            if (optionalEmployee.isEmpty()) {
//
//                System.out.println(
//                        "Employee associated with "
//                                + "this request was not found."
//                );
//
//                return;
//            }
//
//
//            Employee employee =
//                    optionalEmployee.get();
//
//
//            // =====================================================
//            // DETERMINE APPROVER
//            // =====================================================
//
//            String approverId =
//                    employee.getManagerId();
//
//
//            if (approverId == null ||
//                    approverId.isBlank()) {
//
//                System.out.println(
//                        "No manager is assigned to this employee. "
//                                + "Approval cannot be submitted."
//                );
//
//                return;
//            }
//
//
//            System.out.println(
//                    "Approver Manager ID : "
//                            + approverId
//            );
//
//
//            // =====================================================
//            // CREATE APPROVAL
//            // =====================================================
//
//            Approval approval =
//                    new Approval(
//                            approvalId,
//                            requestId,
//                            approverId,
//                            request.getPriority(),
//                            LocalDateTime.now()
//                    );
//
//
//            // =====================================================
//            // SUBMIT
//            // =====================================================
//
//            approvalService
//                    .submitForApproval(
//                            approval
//                    );
//
//
//            System.out.println(
//                    "Request submitted for approval successfully."
//            );
//
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Error: " + e.getMessage()
//            );
//        }
//    }
//
//
//    // =========================================================
//    // PENDING APPROVALS
//    // =========================================================
//
//    private void viewPendingApprovals() {
//
//        try {
//
//            List<Approval> approvals =
//                    approvalService
//                            .getPendingApprovals();
//
//            if (approvals.isEmpty()) {
//
//                System.out.println(
//                        "No pending approvals."
//                );
//
//                return;
//            }
//
//            int pageSize =
//                    InputUtility.readInt(
//                            "Enter page size: "
//                    );
//
//            if (pageSize <= 0) {
//
//                System.out.println(
//                        "Page size must be greater than zero."
//                );
//
//                return;
//            }
//
//            int totalPages =
//                    PaginationUtility.getTotalPages(
//                            approvals.size(),
//                            pageSize
//                    );
//
//            int currentPage = 1;
//
//            while (true) {
//
//                List<Approval> page =
//                        PaginationUtility.getPage(
//                                approvals,
//                                currentPage,
//                                pageSize
//                        );
//
//                List<String[]> rows =
//                        page.stream()
//                                .map(approval ->
//                                        new String[]{
//                                                approval.getApprovalId(),
//                                                approval.getRequestId(),
//                                                approval.getApproverId(),
//                                                String.valueOf(
//                                                        approval.getPriority()),
//                                                approval.getStatus() != null
//                                                        ? approval.getStatus().name()
//                                                        : "",
//                                                String.valueOf(
//                                                        approval.getRequestedAt())
//                                        })
//                                .toList();
//
//                TablePrinter.printTable(
//                        "PENDING APPROVALS",
//                        new String[]{
//                                "APPROVAL ID",
//                                "REQUEST ID",
//                                "APPROVER",
//                                "PRIORITY",
//                                "STATUS",
//                                "REQUESTED AT"
//                        },
//                        rows
//                );
//
//                TablePrinter.printPageInfo(
//                        currentPage,
//                        totalPages
//                );
//
//                System.out.println();
//                System.out.println("1. Next Page");
//                System.out.println("2. Previous Page");
//                System.out.println("0. Back");
//
//                int choice =
//                        InputUtility.readInt(
//                                "Enter choice: "
//                        );
//
//                if (choice == 1) {
//
//                    if (currentPage < totalPages) {
//                        currentPage++;
//                    } else {
//                        System.out.println(
//                                "Already on the last page."
//                        );
//                    }
//
//                } else if (choice == 2) {
//
//                    if (currentPage > 1) {
//                        currentPage--;
//                    } else {
//                        System.out.println(
//                                "Already on the first page."
//                        );
//                    }
//
//                } else if (choice == 0) {
//
//                    break;
//
//                } else {
//
//                    System.out.println(
//                            "Invalid choice."
//                    );
//                }
//            }
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Error: " + e.getMessage()
//            );
//        }
//    }
//
//
//
//
//    // =========================================================
//// APPROVE / REJECT
//// =========================================================
//
//    private void processApproval() {
//
//        try {
//
//            // =====================================================
//            // ONLY MANAGER / ADMIN
//            // =====================================================
//
//            if (SessionManager.isEmployee()) {
//
//                System.out.println(
//                        "Access Denied. Employees cannot approve or reject travel requests."
//                );
//
//                return;
//            }
//
//
//            // =====================================================
//            // REQUEST ID
//            // =====================================================
//
//            String requestId =
//                    InputUtility.readString(
//                            "Enter Request ID: "
//                    ).toUpperCase();
//
//
//            // =====================================================
//            // APPROVER = LOGGED-IN USER
//            // =====================================================
//
//            String approverId =
//                    SessionManager
//                            .getCurrentUser()
//                            .getUserId();
//
//
//            // =====================================================
//            // ACTION
//            // =====================================================
//
//            int action =
//                    InputUtility.readInt(
//                            "Enter Action (1-Approve, 2-Reject): "
//                    );
//
//
//            String remarks =
//                    InputUtility.readString(
//                            "Enter Remarks: "
//                    );
//
//
//            // =====================================================
//            // PROCESS
//            // =====================================================
//
//            if (action == 1) {
//
//                approvalService.approveRequest(
//                        requestId,
//                        approverId,
//                        remarks
//                );
//
//                System.out.println(
//                        "Travel request approved successfully."
//                );
//
//            } else if (action == 2) {
//
//                approvalService.rejectRequest(
//                        requestId,
//                        approverId,
//                        remarks
//                );
//
//                System.out.println(
//                        "Travel request rejected successfully."
//                );
//
//            } else {
//
//                System.out.println(
//                        "Invalid action."
//                );
//            }
//
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Error: " + e.getMessage()
//            );
//        }
//    }
//
//    // =========================================================
//    // CANCEL
//    // =========================================================
//
//    private void cancelTravel() {
//
//        try {
//
//            String requestId =
//                    InputUtility.readString(
//                            "Enter Request ID (Example: TR001): "
//                    ).toUpperCase();
//
//
//            String reason =
//                    InputUtility.readString(
//                            "Enter Cancellation Reason: "
//                    );
//
//
//            travelRequestService
//                    .cancelTravel(
//                            requestId,
//                            reason
//                    );
//
//
//            System.out.println(
//                    "Travel cancelled successfully."
//            );
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Error: " + e.getMessage()
//            );
//        }
//    }
}