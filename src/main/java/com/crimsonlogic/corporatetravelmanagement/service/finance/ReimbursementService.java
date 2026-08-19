package com.crimsonlogic.corporatetravelmanagement.service.finance;

import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationException;
import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationHelper;
import com.crimsonlogic.corporatetravelmanagement.authorization.RolePermissionHelper;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.InvalidExpenseException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.ReimbursementException;
import com.crimsonlogic.corporatetravelmanagement.mapper.ExpenseMapper;
import com.crimsonlogic.corporatetravelmanagement.mapper.ReimbursementMapper;
import com.crimsonlogic.corporatetravelmanagement.mapper.UserMapper;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Reimbursement;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ReimbursementService
        implements IReimbursementService {

    private final ReimbursementMapper reimbursementMapper;
    private final ExpenseMapper expenseMapper;
    private final UserMapper userMapper;

    public ReimbursementService(
            ReimbursementMapper reimbursementMapper,
            ExpenseMapper expenseMapper,
            UserMapper userMapper) {

        this.reimbursementMapper =
                reimbursementMapper;

        this.expenseMapper =
                expenseMapper;

        this.userMapper =
                userMapper;
    }


    // =========================================================
    // CREATE REIMBURSEMENT
    // =========================================================

    @Override
    public void createReimbursement(
            Reimbursement reimbursement,
            HttpSession session)
            throws ReimbursementException {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null) {

            throw new ReimbursementException(
                    "User is not logged in."
            );
        }

        if (reimbursement == null) {

            throw new ReimbursementException(
                    "Reimbursement details cannot be null."
            );
        }

        if (reimbursement.getReimbursementId() == null ||
                reimbursement.getReimbursementId().isBlank()) {

            throw new ReimbursementException(
                    "Reimbursement ID is required."
            );
        }

        if (!ValidationUtility.isValidId(
                reimbursement.getReimbursementId())) {

            throw new ReimbursementException(
                    "Invalid reimbursement ID."
            );
        }

        if (reimbursement.getExpenseId() == null ||
                reimbursement.getExpenseId().isBlank()) {

            throw new ReimbursementException(
                    "Expense ID is required."
            );
        }

        if (reimbursement.getClaimedAmount() <= 0) {

            throw new ReimbursementException(
                    "Claimed amount must be greater than zero."
            );
        }

        // -----------------------------------------------------
        // FIND EXPENSE
        // -----------------------------------------------------

        Expense expense =
                expenseMapper.getExpenseById(
                        reimbursement
                                .getExpenseId()
                                .trim()
                                .toUpperCase()
                );

        if (expense == null) {

            throw new ReimbursementException(
                    "Expense not found."
            );
        }

        // -----------------------------------------------------
        // ONLY EXPENSE OWNER CAN CLAIM
        // -----------------------------------------------------

        if (!expense.getEmployeeId()
                .equalsIgnoreCase(
                        loginUser.getUserId())) {

            throw new AuthorizationException(
                    "You can create reimbursement only for your own expense."
            );
        }

        // -----------------------------------------------------
        // EXPENSE MUST NOT ALREADY BE REIMBURSED
        // -----------------------------------------------------

        if (expense.isReimbursed()) {

            throw new ReimbursementException(
                    "Expense is already reimbursed."
            );
        }

        // -----------------------------------------------------
        // CLAIM CANNOT EXCEED EXPENSE
        // -----------------------------------------------------

        if (reimbursement.getClaimedAmount()
                > expense.getAmount()) {

            throw new ReimbursementException(
                    "Claimed amount cannot exceed expense amount."
            );
        }

        // -----------------------------------------------------
        // DUPLICATE REIMBURSEMENT
        // -----------------------------------------------------

        Reimbursement existing =
                reimbursementMapper
                        .getReimbursementById(
                                reimbursement
                                        .getReimbursementId()
                        );

        if (existing != null) {

            throw new ReimbursementException(
                    "Reimbursement already exists."
            );
        }

        // -----------------------------------------------------
        // EXPENSE ID SHOULD HAVE ONLY ONE CLAIM
        // -----------------------------------------------------

        List<Reimbursement> reimbursements =
                reimbursementMapper
                        .getAllReimbursements();

        boolean alreadyClaimed =
                reimbursements.stream()
                        .anyMatch(item ->
                                item.getExpenseId()
                                        .equalsIgnoreCase(
                                                expense.getExpenseId()
                                        )
                        );

        if (alreadyClaimed) {

            throw new ReimbursementException(
                    "A reimbursement already exists for this expense."
            );
        }

        // -----------------------------------------------------
        // SET OWNER FROM SESSION
        // -----------------------------------------------------

        reimbursement.setEmployeeId(
                loginUser.getUserId()
        );

        if (reimbursement.getSubmittedDate() == null) {

            reimbursement.setSubmittedDate(
                    LocalDate.now()
            );
        }

        if (reimbursement.getStatus() == null) {

            reimbursement.setStatus(
                    com.crimsonlogic.corporatetravelmanagement.enums
                            .ReimbursementStatus.PENDING
            );
        }

        reimbursement.setApprovedAmount(0.0);
        reimbursement.setProcessedDate(null);
        reimbursement.setPaymentMode(null);

        reimbursementMapper.addReimbursement(
                reimbursement
        );
    }


    // =========================================================
    // SEARCH
    // =========================================================

    @Override
    public Optional<Reimbursement>
    searchReimbursementById(
            String reimbursementId,
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null ||
                reimbursementId == null ||
                reimbursementId.isBlank()) {

            return Optional.empty();
        }

        Reimbursement reimbursement =
                reimbursementMapper
                        .getReimbursementById(
                                reimbursementId
                                        .trim()
                                        .toUpperCase()
                        );

        if (reimbursement == null) {

            return Optional.empty();
        }

        if (!AuthorizationHelper
                .canAccessReimbursement(
                        reimbursement,
                        userMapper,session)) {

            return Optional.empty();
        }

        return Optional.of(reimbursement);
    }


    // =========================================================
    // VIEW ALL - ROLE BASED
    // =========================================================

    @Override
    public List<Reimbursement>
    getAllReimbursements(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null) {

            return Collections.emptyList();
        }

        // -----------------------------------------------------
        // ADMIN
        // -----------------------------------------------------

        if (loginUser.getRole()
                == com.crimsonlogic.corporatetravelmanagement.enums.Role.ADMIN) {

            return reimbursementMapper
                    .getAllReimbursements();
        }

        // -----------------------------------------------------
        // MANAGER
        // -----------------------------------------------------

        if (loginUser.getRole()
                == com.crimsonlogic.corporatetravelmanagement.enums.Role.MANAGER) {

            List<String> employeeIds =
                    userMapper.getEmployeesByManager(
                            loginUser.getUserId()
                    );

            if (employeeIds == null ||
                    employeeIds.isEmpty()) {

                return Collections.emptyList();
            }

            return reimbursementMapper
                    .getReimbursementsByEmployees(
                            employeeIds
                    );
        }

        // -----------------------------------------------------
        // EMPLOYEE
        // -----------------------------------------------------

        if (loginUser.getRole()
                == com.crimsonlogic.corporatetravelmanagement.enums.Role.EMPLOYEE) {

            return reimbursementMapper
                    .getReimbursementsByEmployee(
                            loginUser.getUserId()
                    );
        }

        return Collections.emptyList();
    }


    // =========================================================
    // MY REIMBURSEMENTS
    // =========================================================

    @Override
    public List<Reimbursement>
    getMyReimbursements(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null) {

            return Collections.emptyList();
        }

        return reimbursementMapper
                .getReimbursementsByEmployee(
                        loginUser.getUserId()
                );
    }


    // =========================================================
    // PROCESS REIMBURSEMENT
    // =========================================================

    @Override
    public void processReimbursement(
            String reimbursementId,
            double approvedAmount,
            String paymentMode,
            HttpSession session)
            throws ReimbursementException,
            InvalidExpenseException {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null) {

            throw new ReimbursementException(
                    "User is not logged in."
            );
        }

        // -----------------------------------------------------
        // MANAGER / ADMIN ONLY
        // -----------------------------------------------------

        if (loginUser.getRole()
                != com.crimsonlogic.corporatetravelmanagement.enums.Role.MANAGER
                &&
                loginUser.getRole()
                        != com.crimsonlogic.corporatetravelmanagement.enums.Role.ADMIN) {

            throw new AuthorizationException(
                    "Only managers and admins can process reimbursements."
            );
        }

        // -----------------------------------------------------
        // VALIDATION
        // -----------------------------------------------------

        if (reimbursementId == null ||
                reimbursementId.isBlank()) {

            throw new ReimbursementException(
                    "Reimbursement ID is required."
            );
        }

        if (approvedAmount <= 0) {

            throw new ReimbursementException(
                    "Approved amount must be greater than zero."
            );
        }

        if (paymentMode == null ||
                paymentMode.isBlank()) {

            throw new ReimbursementException(
                    "Payment mode is required."
            );
        }

        // -----------------------------------------------------
        // FIND REIMBURSEMENT
        // -----------------------------------------------------

        Reimbursement reimbursement =
                reimbursementMapper
                        .getReimbursementById(
                                reimbursementId
                                        .trim()
                                        .toUpperCase()
                        );

        if (reimbursement == null) {

            throw new ReimbursementException(
                    "Reimbursement not found."
            );
        }

        // -----------------------------------------------------
        // AUTHORIZATION
        // -----------------------------------------------------

        if (!AuthorizationHelper
                .canAccessReimbursement(
                        reimbursement,
                        userMapper,session)) {

            throw new AuthorizationException(
                    "Access denied."
            );
        }

        // -----------------------------------------------------
        // ALREADY PROCESSED
        // -----------------------------------------------------

        if (reimbursement.getApprovedAmount() > 0 ||
                reimbursement.getStatus()
                        != com.crimsonlogic.corporatetravelmanagement.enums
                        .ReimbursementStatus.PENDING) {

            throw new ReimbursementException(
                    "Reimbursement has already been processed."
            );
        }

        // -----------------------------------------------------
        // AMOUNT CHECK
        // -----------------------------------------------------

        if (approvedAmount >
                reimbursement.getClaimedAmount()) {

            throw new ReimbursementException(
                    "Approved amount cannot exceed claimed amount."
            );
        }

        // -----------------------------------------------------
        // FIND EXPENSE
        // -----------------------------------------------------

        Expense expense =
                expenseMapper.getExpenseById(
                        reimbursement.getExpenseId()
                );

        if (expense == null) {

            throw new InvalidExpenseException(
                    "Expense not found."
            );
        }

        // -----------------------------------------------------
        // PROCESS
        // -----------------------------------------------------

        reimbursement.process(
                approvedAmount,
                paymentMode
        );

        expense.markReimbursed();

        reimbursementMapper.updateReimbursement(
                reimbursement
        );

        expenseMapper.updateExpense(
                expense
        );
    }
}