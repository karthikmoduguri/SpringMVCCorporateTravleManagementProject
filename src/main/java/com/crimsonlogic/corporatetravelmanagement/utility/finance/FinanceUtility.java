//package com.crimsonlogic.corporatetravelmanagement.utility.finance;
//
//import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.SessionManager;
//import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;
//import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Reimbursement;
//import com.crimsonlogic.corporatetravelmanagement.service.finance.ExpenseService;
//import com.crimsonlogic.corporatetravelmanagement.service.finance.ReimbursementService;
//import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;
//import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
//import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;
//
//import java.time.LocalDate;
//import java.util.List;
//import java.util.Optional;
//import com.crimsonlogic.corporatetravelmanagement.utility.common.TablePrinter;
//import com.crimsonlogic.corporatetravelmanagement.utility.common.PaginationUtility;
//public class FinanceUtility {
//
//    private final ExpenseService expenseService;
//    private final ReimbursementService reimbursementService;
//
//    public FinanceUtility(
//            ExpenseService expenseService,
//            ReimbursementService reimbursementService) {
//
//        this.expenseService = expenseService;
//        this.reimbursementService = reimbursementService;
//    }
//
//    // =========================================================
//    // FINANCE MENU
//    // =========================================================
//
//    public void financeMenu() {
//
//        int choice;
//
//        do {
//
//            System.out.println(
//                    "\n========== EXPENSE & REIMBURSEMENT =========="
//            );
//
//            System.out.println("1. Submit Expense");
//            System.out.println("2. View Expenses");
//            System.out.println("3. Create Reimbursement");
//            System.out.println("4. Process Reimbursement");
//            System.out.println("5. View Reimbursements");
//            System.out.println("0. Back");
//
//            choice =
//                    InputUtility.readInt(
//                            "Enter choice: "
//                    );
//
//            switch (choice) {
//
//                case 1 -> submitExpense();
//
//                case 2 -> viewAllExpenses();
//
//                case 3 -> createReimbursement();
//
//                case 4 -> processReimbursement();
//
//                case 5 -> viewAllReimbursements();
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
//    // SUBMIT EXPENSE
//    // =========================================================
//
//    public void submitExpense() {
//
//        try {
//
//            // =================================================
//            // EXPENSE ID - AUTO GENERATED
//            // =================================================
//
//            String expenseId =
//                    IdGenerator.generateExpenseId();
//
//            System.out.println(
//                    "Generated Expense ID : "
//                            + expenseId
//            );
//
//
//            // =================================================
//            // TRAVEL REQUEST
//            // =================================================
//
//            String requestId =
//                    InputUtility.readString(
//                            "Enter Travel Request ID: "
//                    ).toUpperCase();
//
//
//            // =================================================
//            // EMPLOYEE ID
//            // =================================================
//
//            String employeeId;
//
//            /*
//             * Employee:
//             * Take employee ID directly from login session.
//             *
//             * Manager/Admin:
//             * They are acting on behalf of another employee,
//             * therefore they must enter the employee ID.
//             */
//
//            if (SessionManager.isEmployee()) {
//
//                employeeId =
//                        SessionManager
//                                .getCurrentUser()
//                                .getUserId();
//
//                System.out.println(
//                        "Employee ID : "
//                                + employeeId
//                );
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
//            // =================================================
//            // EXPENSE DETAILS
//            // =================================================
//
//            String category =
//                    InputUtility.readString(
//                            "Enter Category " +
//                                    "(Example: FOOD / HOTEL / TRANSPORT): "
//                    ).toUpperCase();
//
//
//            LocalDate expenseDate =
//                    InputUtility.readDate(
//                            "Enter Expense Date"
//                    );
//
//
//            double amount =
//                    InputUtility.readDouble(
//                            "Enter Expense Amount: "
//                    );
//
//
//            String description =
//                    InputUtility.readString(
//                            "Enter Description: "
//                    );
//
//
//            String receiptNumber =
//                    InputUtility.readString(
//                            "Enter Receipt Number: "
//                    ).toUpperCase();
//
//
//            // =================================================
//            // VALIDATION
//            // =================================================
//
//            if (!ValidationUtility.isValidId(requestId)) {
//
//                System.out.println(
//                        "Invalid Travel Request ID."
//                );
//
//                return;
//            }
//
//
//            if (!ValidationUtility.isValidId(employeeId)) {
//
//                System.out.println(
//                        "Invalid Employee ID."
//                );
//
//                return;
//            }
//
//
//            if (!ValidationUtility.isValidAmount(amount)) {
//
//                System.out.println(
//                        "Expense amount must be greater than zero."
//                );
//
//                return;
//            }
//
//
//            // =================================================
//            // CREATE EXPENSE
//            // =================================================
//
//            Expense expense =
//                    new Expense(
//                            expenseId,
//                            requestId,
//                            employeeId,
//                            category,
//                            expenseDate,
//                            amount,
//                            description,
//                            receiptNumber
//                    );
//
//
////            expenseService.submitExpense(
////                    expense
////            );
//
//
//            System.out.println(
//                    "Expense submitted successfully."
//            );
//
//            System.out.println(expense);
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
//    // VIEW EXPENSES
//    // =========================================================
//
////    public void viewAllExpenses() {
////
////        System.out.println(
////                "\n--- EXPENSE LIST ---"
////        );
////
////        List<Expense> expenses;
////
////        // ===============================
////        // ADMIN
////        // ===============================
////
////        if (SessionManager.isAdmin()) {
////
////            expenses =
////                    expenseService.getAllExpenses();
////
////        } else {
////
////            // Manager -> team expenses
////            // Employee -> own expenses
////            expenses =
////                    expenseService.getMyExpenses();
////        }
////
////        if (expenses == null ||
////                expenses.isEmpty()) {
////
////            System.out.println(
////                    "No expenses available."
////            );
////
////            return;
////        }
////
////        int pageSize =
////                InputUtility.readInt(
////                        "Enter page size: "
////                );
////
////        if (pageSize <= 0) {
////
////            System.out.println(
////                    "Page size must be greater than zero."
////            );
////
////            return;
////        }
////
////        int totalPages =
////                PaginationUtility.getTotalPages(
////                        expenses.size(),
////                        pageSize
////                );
////
////        int currentPage = 1;
////
////        while (true) {
////
////            List<Expense> page =
////                    PaginationUtility.getPage(
////                            expenses,
////                            currentPage,
////                            pageSize
////                    );
////
////            List<String[]> rows =
////                    page.stream()
////                            .map(expense ->
////                                    new String[]{
////                                            expense.getExpenseId(),
////                                            expense.getRequestId(),
////                                            expense.getEmployeeId(),
////                                            expense.getCategory(),
////                                            String.valueOf(
////                                                    expense.getExpenseDate()),
////                                            String.valueOf(
////                                                    expense.getAmount()),
////                                            expense.isReimbursed()
////                                                    ? "YES"
////                                                    : "NO",
////                                            String.valueOf(expense.getStatus())
////                                    })
////                            .toList();
////
////            TablePrinter.printTable(
////                    "EXPENSES",
////                    new String[]{
////                            "EXPENSE ID",
////                            "REQUEST ID",
////                            "EMPLOYEE ID",
////                            "CATEGORY",
////                            "DATE",
////                            "AMOUNT",
////                            "REIMBURSED",
////                            "STATUS"
////                    },
////                    rows
////            );
////
////            TablePrinter.printPageInfo(
////                    currentPage,
////                    totalPages
////            );
////
////            System.out.println();
////            System.out.println("1. Next Page");
////            System.out.println("2. Previous Page");
////            System.out.println("0. Back");
////
////            int choice =
////                    InputUtility.readInt(
////                            "Enter choice: "
////                    );
////
////            if (choice == 1) {
////
////                if (currentPage < totalPages) {
////
////                    currentPage++;
////
////                } else {
////
////                    System.out.println(
////                            "Already on the last page."
////                    );
////                }
////
////            } else if (choice == 2) {
////
////                if (currentPage > 1) {
////
////                    currentPage--;
////
////                } else {
////
////                    System.out.println(
////                            "Already on the first page."
////                    );
////                }
////
////            } else if (choice == 0) {
////
////                break;
////
////            } else {
////
////                System.out.println(
////                        "Invalid choice."
////                );
////            }
////        }
////    }
//
//
//    // =========================================================
//    // CREATE REIMBURSEMENT
//    // =========================================================
//
////    public void createReimbursement() {
////
////        try {
////
////            // =================================================
////            // REIMBURSEMENT ID - AUTO GENERATED
////            // =================================================
////
////            String reimbursementId =
////                    IdGenerator
////                            .generateReimbursementId();
////
////            System.out.println(
////                    "Generated Reimbursement ID : "
////                            + reimbursementId
////            );
////
////
////            // =================================================
////            // EXPENSE ID
////            // =================================================
////
////            String expenseId =
////                    InputUtility.readString(
////                            "Enter Expense ID: "
////                    ).toUpperCase();
////
////
////            // =================================================
////            // FIND EXPENSE
////            // =================================================
////
////            Optional<Expense> optionalExpense =
////                    expenseService
////                            .searchExpenseById(
////                                    expenseId
////                            );
////
////
////            if (optionalExpense.isEmpty()) {
////
////                System.out.println(
////                        "Expense not found."
////                );
////
////                return;
////            }
////
////
////            Expense expense =
////                    optionalExpense.get();
////
////
////            // =================================================
////            // CHECK REIMBURSEMENT STATUS
////            // =================================================
////
////            if (expense.isReimbursed()) {
////
////                System.out.println(
////                        "Expense is already reimbursed."
////                );
////
////                return;
////            }
////
////
////            // =================================================
////            // SUBMITTED DATE
////            // =================================================
////
////            LocalDate submittedDate =
////                    LocalDate.now();
////
////
////            // =================================================
////            // DUE DATE
////            // =================================================
////
////            LocalDate dueDate =
////                    InputUtility.readDate(
////                            "Enter Reimbursement Due Date"
////                    );
////
////
////            if (dueDate.isBefore(
////                    submittedDate)) {
////
////                System.out.println(
////                        "Due date cannot be before submitted date."
////                );
////
////                return;
////            }
////
////
////            // =================================================
////            // CREATE REIMBURSEMENT
////            // =================================================
////
////            Reimbursement reimbursement =
////                    new Reimbursement(
////                            reimbursementId,
////                            expense.getExpenseId(),
////                            expense.getEmployeeId(),
////                            expense.getAmount(),
////                            submittedDate,
////                            dueDate
////                    );
////
////
////            reimbursementService
////                    .createReimbursement(
////                            reimbursement
////                    );
////
////
////            System.out.println(
////                    "Reimbursement created successfully."
////            );
////
////            System.out.println(
////                    reimbursement
////            );
////
////
////        } catch (Exception e) {
////
////            System.out.println(
////                    "Error: " + e.getMessage()
////            );
////        }
////    }
//
//
//    // =========================================================
//    // PROCESS REIMBURSEMENT
//    // =========================================================
//
//    public void processReimbursement() {
//
//        try {
//
//            /*
//             * IMPORTANT:
//             *
//             * Employee should NOT be allowed to process
//             * reimbursement.
//             *
//             * This check is kept here for better UX.
//             *
//             * The actual security must ALSO exist inside
//             * ReimbursementService.
//             */
//
//            if (SessionManager.isEmployee()) {
//
//                System.out.println(
//                        "Access Denied. Employees cannot process reimbursements."
//                );
//
//                return;
//            }
//
//
//            String reimbursementId =
//                    InputUtility.readString(
//                            "Enter Reimbursement ID: "
//                    ).toUpperCase();
//
//
//            double approvedAmount =
//                    InputUtility.readDouble(
//                            "Enter Approved Amount: "
//                    );
//
//
//            String paymentMode =
//                    InputUtility.readString(
//                            "Enter Payment Mode " +
//                                    "(Example: BANK / UPI): "
//                    ).toUpperCase();
//
//
//            // =================================================
//            // VALIDATION
//            // =================================================
//
//            if (!ValidationUtility
//                    .isValidAmount(
//                            approvedAmount)) {
//
//                System.out.println(
//                        "Approved amount must be greater than zero."
//                );
//
//                return;
//            }
//
//
//            // =================================================
//            // PROCESS
//            // =================================================
//
//            reimbursementService
//                    .processReimbursement(
//                            reimbursementId,
//                            approvedAmount,
//                            paymentMode
//                    );
//
//
//            System.out.println(
//                    "Reimbursement processed successfully."
//            );
//
//
//            reimbursementService
//                    .searchReimbursementById(
//                            reimbursementId
//                    )
//                    .ifPresent(
//                            System.out::println
//                    );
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
//    // VIEW REIMBURSEMENTS
//    // =========================================================
//
//    public void viewAllReimbursements() {
//
//        System.out.println(
//                "\n--- REIMBURSEMENT LIST ---"
//        );
//
//        List<Reimbursement> reimbursements;
//
//        // ===============================
//        // ADMIN
//        // ===============================
//
//        if (SessionManager.isAdmin()) {
//
//            reimbursements =
//                    reimbursementService
//                            .getAllReimbursements();
//
//        } else {
//
//            // Manager -> team reimbursements
//            // Employee -> own reimbursements
//
//            reimbursements =
//                    reimbursementService
//                            .getMyReimbursements();
//        }
//
//        if (reimbursements == null ||
//                reimbursements.isEmpty()) {
//
//            System.out.println(
//                    "No reimbursements available."
//            );
//
//            return;
//        }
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
//                        reimbursements.size(),
//                        pageSize
//                );
//
//        int currentPage = 1;
//
//        while (true) {
//
//            List<Reimbursement> page =
//                    PaginationUtility.getPage(
//                            reimbursements,
//                            currentPage,
//                            pageSize
//                    );
//
//            List<String[]> rows =
//                    page.stream()
//                            .map(reimbursement ->
//                                    new String[]{
//                                            reimbursement
//                                                    .getReimbursementId(),
//
//                                            reimbursement
//                                                    .getExpenseId(),
//
//                                            reimbursement
//                                                    .getEmployeeId(),
//
//                                            String.valueOf(
//                                                    reimbursement
//                                                            .getClaimedAmount()),
//
//                                            String.valueOf(
//                                                    reimbursement
//                                                            .getApprovedAmount()),
//
//                                            String.valueOf(
//                                                    reimbursement
//                                                            .getSubmittedDate()),
//
//                                            String.valueOf(
//                                                    reimbursement
//                                                            .getDueDate()),
//
//                                            reimbursement
//                                                    .getStatus() != null
//                                                    ? reimbursement
//                                                    .getStatus()
//                                                    .toString()
//                                                    : "",
//
//                                            reimbursement
//                                                    .getPaymentMode() != null
//                                                    ? reimbursement
//                                                    .getPaymentMode()
//                                                    .toString()
//                                                    : ""
//                                    })
//                            .toList();
//
//            TablePrinter.printTable(
//                    "REIMBURSEMENTS",
//                    new String[]{
//                            "REIMBURSEMENT ID",
//                            "EXPENSE ID",
//                            "EMPLOYEE ID",
//                            "CLAIMED",
//                            "APPROVED",
//                            "SUBMITTED",
//                            "DUE DATE",
//                            "STATUS",
//                            "PAYMENT"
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
//}