package com.crimsonlogic.corporatetravelmanagement.service.finance;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.InvalidExpenseException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExpenseService {

    private final List<Expense> expenses = new ArrayList<>();


    // submit the expense
    public void submitExpense(Expense expense) throws InvalidExpenseException {

        if (expense == null || expense.getExpenseId() == null) {

            throw new InvalidExpenseException(
                    "Expense details cannot be null"
            );
        }

        if (expense.getAmount() <= 0) {
            throw new InvalidExpenseException(
                    "Expense amount must be greater than zero"
            );
        }

        boolean duplicate =
                expenses.stream()
                        .anyMatch(existing ->
                                existing.getExpenseId()
                                        .equalsIgnoreCase(
                                                expense.getExpenseId()
                                        )
                        );

        if (duplicate) {

            throw new InvalidExpenseException(
                    "Expense already exists with ID: "
                            + expense.getExpenseId()
            );
        }

        expenses.add(expense);
    }


    // optional lookup of expense by id
    public Optional<Expense> searchExpenseById(String expenseId) {

        return expenses.stream()
                .filter(expense -> expense.getExpenseId()
                                .equalsIgnoreCase(expenseId))
                .findFirst();
    }


    // view all expenses in company
    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }
}