package com.crimsonlogic.corporatetravelmanagement.service.finance;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.InvalidExpenseException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;

import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Optional;

public interface IExpenseService {

    void submitExpense(
            Expense expense,
            HttpSession session)
            throws InvalidExpenseException;

    Optional<Expense> searchExpenseById(
            String expenseId,
            HttpSession session);

    List<Expense> getAllExpenses(
            HttpSession session);

    List<Expense> getMyExpenses(
            HttpSession session);

    void updateExpense(
            Expense expense,
            HttpSession session)
            throws InvalidExpenseException;

    void deleteExpense(
            String expenseId,
            HttpSession session)
            throws InvalidExpenseException;
}