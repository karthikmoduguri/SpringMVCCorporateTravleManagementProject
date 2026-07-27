package com.crimsonlogic.corporatetravelmanagement.utility.finance;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Reimbursement;
import com.crimsonlogic.corporatetravelmanagement.service.finance.ExpenseService;
import com.crimsonlogic.corporatetravelmanagement.service.finance.ReimbursementService;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import java.time.LocalDate;
import java.util.Optional;

public class FinanceUtility {

    private final ExpenseService expenseService;
    private final ReimbursementService reimbursementService;


    public FinanceUtility(
            ExpenseService expenseService,
            ReimbursementService reimbursementService) {

        this.expenseService = expenseService;
        this.reimbursementService = reimbursementService;
    }


    // =========================================================
    // FINANCE MENU
    // =========================================================

    public void financeMenu() {

        int choice;

        do {

            System.out.println(
                    "\n========== EXPENSE & REIMBURSEMENT =========="
            );

            System.out.println("1. Submit Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Create Reimbursement");
            System.out.println("4. Process Reimbursement");
            System.out.println("5. View Reimbursements");
            System.out.println("0. Back");


            choice =
                    InputUtility.readInt(
                            "Enter choice: "
                    );


            switch (choice) {

                case 1 -> submitExpense();

                case 2 -> viewAllExpenses();

                case 3 -> createReimbursement();

                case 4 -> processReimbursement();

                case 5 -> viewAllReimbursements();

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
    // SUBMIT EXPENSE
    // =========================================================

    public void submitExpense() {

        try {

            String expenseId =
                    InputUtility.readString(
                            "Enter Expense ID (Example: EXP001): "
                    ).toUpperCase();


            String requestId =
                    InputUtility.readString(
                            "Enter Travel Request ID (Example: TR001): "
                    ).toUpperCase();


            String employeeId =
                    InputUtility.readString(
                            "Enter Employee ID (Example: EMP001): "
                    ).toUpperCase();


            String category =
                    InputUtility.readString(
                            "Enter Category " +
                                    "(Example: FOOD / HOTEL / TRANSPORT): "
                    ).toUpperCase();


            LocalDate expenseDate =
                    InputUtility.readDate(
                            "Enter Expense Date"
                    );


            double amount =
                    InputUtility.readDouble(
                            "Enter Expense Amount: "
                    );


            String description =
                    InputUtility.readString(
                            "Enter Description: "
                    );


            String receiptNumber =
                    InputUtility.readString(
                            "Enter Receipt Number " +
                                    "(Example: REC001): "
                    ).toUpperCase();


            if (!ValidationUtility.isValidId(expenseId)) {

                System.out.println(
                        "Invalid Expense ID. Example: EXP001"
                );

                return;
            }


            if (!ValidationUtility.isValidAmount(amount)) {

                System.out.println(
                        "Expense amount must be greater than zero."
                );

                return;
            }


            Expense expense =
                    new Expense(
                            expenseId,
                            requestId,
                            employeeId,
                            category,
                            expenseDate,
                            amount,
                            description,
                            receiptNumber
                    );


            expenseService.submitExpense(expense);


            System.out.println(
                    "Expense submitted successfully."
            );

            System.out.println(expense);

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // VIEW EXPENSES
    // =========================================================

    public void viewAllExpenses() {

        System.out.println(
                "\n--- EXPENSE LIST ---"
        );


        if (expenseService
                .getAllExpenses()
                .isEmpty()) {

            System.out.println(
                    "No expenses available."
            );

            return;
        }


        expenseService
                .getAllExpenses()
                .forEach(System.out::println);
    }


    // =========================================================
    // CREATE REIMBURSEMENT
    // =========================================================

    public void createReimbursement() {

        try {

            String reimbursementId =
                    InputUtility.readString(
                            "Enter Reimbursement ID " +
                                    "(Example: REI001): "
                    ).toUpperCase();


            String expenseId =
                    InputUtility.readString(
                            "Enter Expense ID " +
                                    "(Example: EXP001): "
                    ).toUpperCase();


            Optional<Expense> optionalExpense =
                    expenseService
                            .searchExpenseById(
                                    expenseId
                            );


            if (optionalExpense.isEmpty()) {

                System.out.println(
                        "Expense not found."
                );

                return;
            }


            Expense expense =
                    optionalExpense.get();


            if (expense.isReimbursed()) {

                System.out.println(
                        "Expense is already reimbursed."
                );

                return;
            }


            LocalDate submittedDate =
                    LocalDate.now();


            LocalDate dueDate =
                    InputUtility.readDate(
                            "Enter Reimbursement Due Date"
                    );


            if (dueDate.isBefore(submittedDate)) {

                System.out.println(
                        "Due date cannot be before submitted date."
                );

                return;
            }


            Reimbursement reimbursement =
                    new Reimbursement(
                            reimbursementId,
                            expense.getExpenseId(),
                            expense.getEmployeeId(),
                            expense.getAmount(),
                            submittedDate,
                            dueDate
                    );


            reimbursementService
                    .createReimbursement(
                            reimbursement
                    );


            System.out.println(
                    "Reimbursement created successfully."
            );

            System.out.println(reimbursement);

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // PROCESS REIMBURSEMENT
    // =========================================================

    public void processReimbursement() {

        try {

            String reimbursementId =
                    InputUtility.readString(
                            "Enter Reimbursement ID " +
                                    "(Example: REI001): "
                    ).toUpperCase();


            double approvedAmount =
                    InputUtility.readDouble(
                            "Enter Approved Amount: "
                    );


            String paymentMode =
                    InputUtility.readString(
                            "Enter Payment Mode " +
                                    "(Example: BANK / UPI): "
                    ).toUpperCase();


            if (!ValidationUtility
                    .isValidAmount(approvedAmount)) {

                System.out.println(
                        "Approved amount must be greater than zero."
                );

                return;
            }


            reimbursementService
                    .processReimbursement(
                            reimbursementId,
                            approvedAmount,
                            paymentMode,
                            expenseService
                    );


            System.out.println(
                    "Reimbursement processed successfully."
            );


            reimbursementService
                    .searchReimbursementById(
                            reimbursementId
                    )
                    .ifPresent(
                            System.out::println
                    );

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // VIEW REIMBURSEMENTS
    // =========================================================

    public void viewAllReimbursements() {

        System.out.println(
                "\n--- REIMBURSEMENT LIST ---"
        );


        if (reimbursementService
                .getAllReimbursements()
                .isEmpty()) {

            System.out.println(
                    "No reimbursements available."
            );

            return;
        }


        reimbursementService
                .getAllReimbursements()
                .forEach(System.out::println);
    }
}