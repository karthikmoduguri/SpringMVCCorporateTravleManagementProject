package com.crimsonlogic.corporatetravelmanagement.service.finance;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.InvalidExpenseException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.ReimbursementException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Reimbursement;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReimbursementService {

    private final List<Reimbursement> reimbursements =
            new ArrayList<>();


    // create reimburse
    public void createReimbursement(Reimbursement reimbursement) throws ReimbursementException {

        if (reimbursement == null || reimbursement.getReimbursementId() == null) {

            throw new ReimbursementException(
                    "Reimbursement details cannot be null"
            );
        }

        if (reimbursement.getClaimedAmount() <= 0) {

            throw new ReimbursementException(
                    "Claimed amount must be greater than zero"
            );
        }

        boolean duplicate =
                reimbursements.stream()
                        .anyMatch(existing ->
                                existing.getReimbursementId()
                                        .equalsIgnoreCase(
                                                reimbursement
                                                        .getReimbursementId()
                                        )
                        );

        if (duplicate) {

            throw new ReimbursementException(
                    "Reimbursement already exists with ID: "
                            + reimbursement.getReimbursementId()
            );
        }

        reimbursements.add(reimbursement);
    }


    // Optional lookup for reimburse
    public Optional<Reimbursement> searchReimbursementById(String reimbursementId) {

        return reimbursements.stream()
                .filter(reimbursement ->
                        reimbursement
                                .getReimbursementId()
                                .equalsIgnoreCase(reimbursementId))
                .findFirst();
    }


    // Process the request of reimburse
    public void processReimbursement(
            String reimbursementId,
            double approvedAmount,
            String paymentMode,
            ExpenseService expenseService) throws ReimbursementException, InvalidExpenseException {

        Reimbursement reimbursement = searchReimbursementById(reimbursementId)
                        .orElseThrow(() -> new ReimbursementException(
                                        "Reimbursement not found with ID: " + reimbursementId
                                )
                        );

        if ("PROCESSED".equalsIgnoreCase(reimbursement.getStatus())) {
            throw new ReimbursementException(
                    "Reimbursement is already processed"
            );
        }

        if (approvedAmount <= 0) {
            throw new ReimbursementException(
                    "Approved amount must be greater than zero"
            );
        }

        if (approvedAmount > reimbursement.getClaimedAmount()) {
            throw new ReimbursementException(
                    "Approved amount cannot exceed claimed amount"
            );
        }


        Expense expense = expenseService.searchExpenseById(
                                reimbursement.getExpenseId()
                        )
                        .orElseThrow(() -> new InvalidExpenseException(
                                        "Expense not found with ID: "
                                                + reimbursement.getExpenseId()
                                ));


        reimbursement.process(approvedAmount, paymentMode);

        expense.markReimbursed();
    }


    // view all reimbursements
    public List<Reimbursement> getAllReimbursements() {

        return new ArrayList<>(reimbursements);
    }
}