package com.crimsonlogic.corporatetravelmanagement.service.finance;

import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationException;
import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationHelper;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.InvalidExpenseException;
import com.crimsonlogic.corporatetravelmanagement.mapper.ExpenseMapper;
import com.crimsonlogic.corporatetravelmanagement.mapper.UserMapper;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService implements IExpenseService {

    private final ExpenseMapper expenseMapper;
    private final UserMapper userMapper;

    public ExpenseService(
            ExpenseMapper expenseMapper,
            UserMapper userMapper) {

        this.expenseMapper = expenseMapper;
        this.userMapper = userMapper;
    }

    // =========================================================
    // SUBMIT EXPENSE
    // =========================================================

    @Override
    public void submitExpense(
            Expense expense,
            HttpSession session)
            throws InvalidExpenseException {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null) {

            throw new InvalidExpenseException(
                    "User is not logged in."
            );
        }

        if (expense == null) {

            throw new InvalidExpenseException(
                    "Expense details cannot be null."
            );
        }

        if (expense.getExpenseId() == null ||
                expense.getExpenseId().isBlank()) {

            throw new InvalidExpenseException(
                    "Expense ID is required."
            );
        }

        if (!ValidationUtility.isValidId(
                expense.getExpenseId())) {

            throw new InvalidExpenseException(
                    "Invalid expense ID."
            );
        }

        if (expense.getRequestId() == null ||
                expense.getRequestId().isBlank()) {

            throw new InvalidExpenseException(
                    "Travel request ID is required."
            );
        }

        if (expense.getAmount() <= 0) {

            throw new InvalidExpenseException(
                    "Expense amount must be greater than zero."
            );
        }

        // -----------------------------------------------------
        // EMPLOYEE ID MUST COME FROM SESSION
        // -----------------------------------------------------

        expense.setEmployeeId(
                loginUser.getUserId()
        );

        // -----------------------------------------------------
        // DUPLICATE CHECK
        // -----------------------------------------------------

        Expense existing =
                expenseMapper.getExpenseById(
                        expense.getExpenseId()
                                .trim()
                                .toUpperCase()
                );

        if (existing != null) {

            throw new InvalidExpenseException(
                    "Expense already exists."
            );
        }

        // -----------------------------------------------------
        // AUTHORIZATION
        // -----------------------------------------------------

        if (!AuthorizationHelper.canAccessExpense(
                expense,
                userMapper,session)) {

            throw new AuthorizationException(
                    "Access denied."
            );
        }

        // -----------------------------------------------------
        // DEFAULT VALUES
        // -----------------------------------------------------

        if (expense.getStatus() == null) {

            expense.setStatus(
                    com.crimsonlogic.corporatetravelmanagement.enums.ExpenseStatus.SUBMITTED
            );
        }

        expenseMapper.addExpense(expense);
    }


    // =========================================================
    // SEARCH
    // =========================================================

    @Override
    public Optional<Expense> searchExpenseById(
            String expenseId,
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null ||
                expenseId == null ||
                expenseId.isBlank()) {

            return Optional.empty();
        }

        Expense expense =
                expenseMapper.getExpenseById(
                        expenseId.trim().toUpperCase()
                );

        if (expense == null) {

            return Optional.empty();
        }

        if (!AuthorizationHelper.canAccessExpense(
                expense,
                userMapper,session)) {

            return Optional.empty();
        }

        return Optional.of(expense);
    }


    // =========================================================
    // VIEW ALL - ROLE BASED
    // =========================================================

    @Override
    public List<Expense> getAllExpenses(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null) {

            return Collections.emptyList();
        }

        Role role =
                loginUser.getRole();

        // -----------------------------------------------------
        // ADMIN
        // -----------------------------------------------------

        if (role == Role.ADMIN) {

            return expenseMapper.getAllExpenses();
        }

        // -----------------------------------------------------
        // MANAGER
        // -----------------------------------------------------

        if (role == Role.MANAGER) {

            List<String> employeeIds =
                    userMapper.getEmployeesByManager(
                            loginUser.getUserId()
                    );

            if (employeeIds == null ||
                    employeeIds.isEmpty()) {

                return Collections.emptyList();
            }

            return expenseMapper.getExpensesByEmployees(
                    employeeIds
            );
        }

        // -----------------------------------------------------
        // EMPLOYEE
        // -----------------------------------------------------

        if (role == Role.EMPLOYEE) {

            return expenseMapper
                    .getExpensesByEmployee(
                            loginUser.getUserId()
                    );
        }

        return Collections.emptyList();
    }


    // =========================================================
    // MY EXPENSES
    // =========================================================

    @Override
    public List<Expense> getMyExpenses(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null) {

            return Collections.emptyList();
        }

        return expenseMapper.getExpensesByEmployee(
                loginUser.getUserId()
        );
    }


    // =========================================================
    // UPDATE EXPENSE
    // =========================================================

    @Override
    public void updateExpense(
            Expense expense,
            HttpSession session)
            throws InvalidExpenseException {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null) {

            throw new InvalidExpenseException(
                    "User is not logged in."
            );
        }

        if (expense == null ||
                expense.getExpenseId() == null) {

            throw new InvalidExpenseException(
                    "Expense details are required."
            );
        }

        Expense existing =
                expenseMapper.getExpenseById(
                        expense.getExpenseId()
                                .trim()
                                .toUpperCase()
                );

        if (existing == null) {

            throw new InvalidExpenseException(
                    "Expense not found."
            );
        }

        if (!AuthorizationHelper.canAccessExpense(
                existing,
                userMapper,session)) {

            throw new AuthorizationException(
                    "Access denied."
            );
        }

        if (existing.isReimbursed()) {

            throw new InvalidExpenseException(
                    "Reimbursed expense cannot be modified."
            );
        }

        if (expense.getAmount() <= 0) {

            throw new InvalidExpenseException(
                    "Expense amount must be greater than zero."
            );
        }

        // Preserve ownership and immutable fields

        expense.setEmployeeId(
                existing.getEmployeeId()
        );

        expense.setRequestId(
                existing.getRequestId()
        );

        expense.setExpenseDate(
                existing.getExpenseDate()
        );

        expense.setReceiptNumber(
                existing.getReceiptNumber()
        );

        expenseMapper.updateExpense(expense);
    }


    // =========================================================
    // DELETE EXPENSE
    // =========================================================

    @Override
    public void deleteExpense(
            String expenseId,
            HttpSession session)
            throws InvalidExpenseException {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null) {

            throw new InvalidExpenseException(
                    "User is not logged in."
            );
        }

        Expense expense =
                expenseMapper.getExpenseById(
                        expenseId
                                .trim()
                                .toUpperCase()
                );

        if (expense == null) {

            throw new InvalidExpenseException(
                    "Expense not found."
            );
        }

        if (!AuthorizationHelper.canAccessExpense(
                expense,
                userMapper,session)) {

            throw new AuthorizationException(
                    "Access denied."
            );
        }

        if (expense.isReimbursed()) {

            throw new InvalidExpenseException(
                    "Reimbursed expense cannot be deleted."
            );
        }

        expenseMapper.deleteExpense(
                expense.getExpenseId()
        );
    }
}