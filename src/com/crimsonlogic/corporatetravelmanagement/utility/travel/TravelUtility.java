package com.crimsonlogic.corporatetravelmanagement.utility.travel;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.policy.TravelPolicy;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Approval;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;
import com.crimsonlogic.corporatetravelmanagement.service.employee.EmployeeService;
import com.crimsonlogic.corporatetravelmanagement.service.policy.TravelPolicyService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.ApprovalService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.TravelRequestService;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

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


    public void travelMenu() {

        int choice;

        do {

            System.out.println(
                    "\n========== TRAVEL MANAGEMENT =========="
            );

            System.out.println("1. Create Travel Request");
            System.out.println("2. Search Travel Request");
            System.out.println("3. View All Travel Requests");
            System.out.println("4. View Travel History");
            System.out.println("5. Submit For Approval");
            System.out.println("6. View Pending Approvals");
            System.out.println("7. Approve / Reject Travel Request");
            System.out.println("8. Cancel Travel");
            System.out.println("0. Back");


            choice =
                    InputUtility.readInt(
                            "Enter choice: "
                    );


            switch (choice) {

                case 1 -> createTravelRequest();

                case 2 -> searchTravelRequest();

                case 3 -> viewAllTravelRequests();

                case 4 -> viewTravelHistory();

                case 5 -> submitForApproval();

                case 6 -> viewPendingApprovals();

                case 7 -> processApproval();

                case 8 -> cancelTravel();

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
    // CREATE TRAVEL REQUEST
    // =========================================================

    private void createTravelRequest() {

        try {

            String requestId =
                    InputUtility.readString(
                            "Enter Request ID (Example: TR001): "
                    ).toUpperCase();


            String employeeId =
                    InputUtility.readString(
                            "Enter Employee ID (Example: EMP001): "
                    ).toUpperCase();


            if (!ValidationUtility.isValidId(requestId)) {

                System.out.println(
                        "Invalid Request ID. Example: TR001"
                );

                return;
            }


            Optional<Employee> optionalEmployee =
                    employeeService
                            .searchEmployeeById(employeeId);


            if (optionalEmployee.isEmpty()) {

                System.out.println(
                        "Employee not found."
                );

                return;
            }


            String source =
                    InputUtility.readString(
                            "Enter Source (Example: Hyderabad): "
                    );


            String destination =
                    InputUtility.readString(
                            "Enter Destination (Example: Bengaluru): "
                    );


            String purpose =
                    InputUtility.readString(
                            "Enter Purpose (Example: Client Meeting): "
                    );


            LocalDate departureDate =
                    InputUtility.readDate(
                            "Enter Departure Date"
                    );


            LocalDate returnDate =
                    InputUtility.readDate(
                            "Enter Return Date"
                    );


            double estimatedCost =
                    InputUtility.readDouble(
                            "Enter Estimated Cost (Example: 15000): "
                    );


            int priority =
                    InputUtility.readInt(
                            "Enter Priority (1-High, 2-Medium, 3-Low): "
                    );


            if (!ValidationUtility
                    .isValidTravelDates(
                            departureDate,
                            returnDate)) {

                System.out.println(
                        "Invalid travel dates."
                );

                return;
            }


            if (!ValidationUtility
                    .isValidAmount(estimatedCost)) {

                System.out.println(
                        "Estimated cost must be greater than zero."
                );

                return;
            }


            if (priority < 1 || priority > 3) {

                System.out.println(
                        "Priority must be 1, 2 or 3."
                );

                return;
            }


            TravelRequest request =
                    new TravelRequest(
                            requestId,
                            employeeId,
                            source,
                            destination,
                            purpose,
                            LocalDate.now(),
                            departureDate,
                            returnDate,
                            estimatedCost,
                            priority
                    );


            Employee employee =
                    optionalEmployee.get();


            /*
             * Simple policy:
             * employee department travel budget
             * becomes maximum allowed trip budget.
             */
            TravelPolicy policy =
                    new TravelPolicy(
                            "POL001",
                            "Department Travel Policy",
                            employee.getDepartment()
                                    .getDepartmentId(),
                            employee.getDepartment()
                                    .getTravelBudget(),
                            true
                    );


            try {

                travelPolicyService
                        .validateTravelRequest(
                                request,
                                policy
                        );

                System.out.println(
                        "Policy Check: VALID"
                );

            } catch (Exception e) {

                request.setPolicyViolated(true);

                System.out.println(
                        "Policy Check: VIOLATED - "
                                + e.getMessage()
                );
            }


            travelRequestService
                    .createTravelRequest(request);


            System.out.println(
                    "Travel request created successfully."
            );

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // SEARCH
    // =========================================================

    private void searchTravelRequest() {

        String requestId =
                InputUtility.readString(
                        "Enter Request ID (Example: TR001): "
                ).toUpperCase();


        travelRequestService
                .searchRequestById(requestId)
                .ifPresentOrElse(
                        System.out::println,

                        () ->
                                System.out.println(
                                        "Travel request not found."
                                )
                );
    }


    // =========================================================
    // VIEW ALL
    // =========================================================

    private void viewAllTravelRequests() {

        System.out.println(
                "\n--- TRAVEL REQUESTS ---"
        );


        if (travelRequestService
                .getAllTravelRequests()
                .isEmpty()) {

            System.out.println(
                    "No travel requests available."
            );

            return;
        }


        travelRequestService
                .getAllTravelRequests()
                .forEach(System.out::println);
    }


    // =========================================================
    // HISTORY
    // =========================================================

    private void viewTravelHistory() {

        String employeeId =
                InputUtility.readString(
                        "Enter Employee ID (Example: EMP001): "
                ).toUpperCase();


        var history =
                travelRequestService
                        .getTravelHistory(employeeId);


        if (history.isEmpty()) {

            System.out.println(
                    "No travel history found."
            );

            return;
        }


        System.out.println(
                "\n--- TRAVEL HISTORY ---"
        );


        history.forEach(
                System.out::println
        );
    }


    // =========================================================
    // SUBMIT APPROVAL
    // =========================================================

    private void submitForApproval() {

        try {

            String approvalId =
                    InputUtility.readString(
                            "Enter Approval ID (Example: APR001): "
                    ).toUpperCase();


            String requestId =
                    InputUtility.readString(
                            "Enter Request ID (Example: TR001): "
                    ).toUpperCase();


            String approverId =
                    InputUtility.readString(
                            "Enter Approver Employee ID (Example: EMP002): "
                    ).toUpperCase();


            Optional<TravelRequest> optionalRequest =
                    travelRequestService
                            .searchRequestById(requestId);


            if (optionalRequest.isEmpty()) {

                System.out.println(
                        "Travel request not found."
                );

                return;
            }


            if (employeeService
                    .searchEmployeeById(approverId)
                    .isEmpty()) {

                System.out.println(
                        "Approver employee not found."
                );

                return;
            }


            TravelRequest request =
                    optionalRequest.get();


            if (!"PENDING".equalsIgnoreCase(
                    request.getStatus())) {

                System.out.println(
                        "Only pending requests can be submitted."
                );

                return;
            }


            Approval approval =
                    new Approval(
                            approvalId,
                            requestId,
                            approverId,
                            request.getPriority(),
                            LocalDateTime.now()
                    );


            approvalService
                    .submitForApproval(approval);


            System.out.println(
                    "Request submitted for approval."
            );

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // PENDING APPROVALS
    // =========================================================

    private void viewPendingApprovals() {

        var approvals =
                approvalService
                        .getPendingApprovals();


        if (approvals.isEmpty()) {

            System.out.println(
                    "No pending approvals."
            );

            return;
        }


        System.out.println(
                "\n--- PENDING APPROVALS ---"
        );


        approvals.forEach(
                System.out::println
        );
    }


    // =========================================================
    // APPROVE / REJECT
    // =========================================================

    private void processApproval() {

        try {

            String requestId =
                    InputUtility.readString(
                            "Enter Request ID (Example: TR001): "
                    ).toUpperCase();


            String approverId =
                    InputUtility.readString(
                            "Enter Approver Employee ID (Example: EMP002): "
                    ).toUpperCase();


            int action =
                    InputUtility.readInt(
                            "Enter Action (1-Approve, 2-Reject): "
                    );


            String remarks =
                    InputUtility.readString(
                            "Enter Remarks: "
                    );


            if (action == 1) {

                approvalService.approveRequest(
                        requestId,
                        approverId,
                        remarks,
                        travelRequestService
                );


                System.out.println(
                        "Travel request approved successfully."
                );

            } else if (action == 2) {

                approvalService.rejectRequest(
                        requestId,
                        approverId,
                        remarks,
                        travelRequestService
                );


                System.out.println(
                        "Travel request rejected successfully."
                );

            } else {

                System.out.println(
                        "Invalid action."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // CANCEL
    // =========================================================

    private void cancelTravel() {

        try {

            String requestId =
                    InputUtility.readString(
                            "Enter Request ID (Example: TR001): "
                    ).toUpperCase();


            String reason =
                    InputUtility.readString(
                            "Enter Cancellation Reason: "
                    );


            travelRequestService
                    .cancelTravel(
                            requestId,
                            reason
                    );


            System.out.println(
                    "Travel cancelled successfully."
            );

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }
}