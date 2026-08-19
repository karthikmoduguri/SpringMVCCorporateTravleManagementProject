package com.crimsonlogic.corporatetravelmanagement.mapper;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;

import java.util.List;

public interface ExpenseMapper {

    int addExpense(Expense expense);

    Expense getExpenseById(String expenseId);

    List<Expense> getAllExpenses();
    List<Expense> getExpensesByEmployee(
            String employeeId);

    List<Expense> getExpensesByEmployees(
            List<String> employeeIds);

    int updateExpense(Expense expense);

    int deleteExpense(String expenseId);

}