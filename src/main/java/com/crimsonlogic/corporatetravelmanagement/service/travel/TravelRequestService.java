package com.crimsonlogic.corporatetravelmanagement.service.travel;

import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationException;
import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationHelper;

import com.crimsonlogic.corporatetravelmanagement.enums.Role;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.BudgetExceededException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelDateException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelPolicyViolationException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;

import com.crimsonlogic.corporatetravelmanagement.mapper.TravelRequestMapper;
import com.crimsonlogic.corporatetravelmanagement.mapper.UserMapper;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.policy.TravelPolicy;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import com.crimsonlogic.corporatetravelmanagement.service.employee.IEmployeeService;
import com.crimsonlogic.corporatetravelmanagement.service.policy.ITravelPolicyService;

import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class TravelRequestService
        implements ITravelRequestService {

    private final TravelRequestMapper travelRequestMapper;

    private final UserMapper userMapper;

    private final IEmployeeService employeeService;

    private final ITravelPolicyService travelPolicyService;


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public TravelRequestService(
            TravelRequestMapper travelRequestMapper,
            UserMapper userMapper,
            IEmployeeService employeeService,
            ITravelPolicyService travelPolicyService) {

        this.travelRequestMapper =
                travelRequestMapper;

        this.userMapper =
                userMapper;

        this.employeeService =
                employeeService;

        this.travelPolicyService =
                travelPolicyService;
    }


    // =========================================================
    // CREATE TRAVEL REQUEST
    // =========================================================

    @Override
    public void createTravelRequest(
            TravelRequest request)
            throws InvalidDataException,
            InvalidTravelDateException {

        if (request == null) {

            throw new InvalidDataException(
                    "Travel request cannot be null."
            );
        }


        // -----------------------------------------------------
        // REQUEST ID
        // -----------------------------------------------------

        if (request.getRequestId() == null ||
                !ValidationUtility.isValidId(
                        request.getRequestId())) {

            throw new InvalidDataException(
                    "Invalid travel request ID."
            );
        }

        request.setRequestId(
                request.getRequestId().toUpperCase()
        );


        // -----------------------------------------------------
        // EMPLOYEE ID
        // -----------------------------------------------------

        if (request.getEmployeeId() == null ||
                !ValidationUtility.isValidId(
                        request.getEmployeeId())) {

            throw new InvalidDataException(
                    "Invalid employee ID."
            );
        }

        request.setEmployeeId(
                request.getEmployeeId().toUpperCase()
        );


        // -----------------------------------------------------
        // EMPLOYEE EXISTENCE
        // -----------------------------------------------------

        Optional<Employee> employee =
                employeeService.searchEmployeeById(
                        request.getEmployeeId()
                );

        if (employee.isEmpty()) {

            throw new InvalidDataException(
                    "Employee not found."
            );
        }


        // -----------------------------------------------------
        // DATES
        // -----------------------------------------------------

        if (!ValidationUtility.isValidTravelDates(
                request.getDepartureDate(),
                request.getReturnDate())) {

            throw new InvalidTravelDateException(
                    "Invalid travel dates."
            );
        }


        // -----------------------------------------------------
        // AMOUNT
        // -----------------------------------------------------

        if (!ValidationUtility.isValidAmount(
                request.getEstimatedCost())) {

            throw new InvalidDataException(
                    "Estimated cost must be greater than zero."
            );
        }


        // -----------------------------------------------------
        // PRIORITY
        // -----------------------------------------------------

        if (request.getPriority() < 1 ||
                request.getPriority() > 3) {

            throw new InvalidDataException(
                    "Priority must be 1, 2 or 3."
            );
        }


        // -----------------------------------------------------
        // DUPLICATE
        // -----------------------------------------------------

        if (travelRequestMapper
                .getTravelRequestById(
                        request.getRequestId()) != null) {

            throw new InvalidDataException(
                    "Travel request already exists."
            );
        }


        // -----------------------------------------------------
        // DEPARTMENT
        // -----------------------------------------------------

        Employee emp = employee.get();

        if (emp.getDepartment() == null) {

            throw new InvalidDataException(
                    "Employee department not found."
            );
        }


        // -----------------------------------------------------
        // POLICY
        // -----------------------------------------------------

        TravelPolicy policy =
                new TravelPolicy(
                        "POL001",
                        "Department Travel Policy",
                        emp.getDepartment()
                                .getDepartmentId(),
                        emp.getDepartment()
                                .getTravelBudget(),
                        true
                );

        try {

            travelPolicyService
                    .validateTravelRequest(
                            request,
                            policy
                    );

        } catch (BudgetExceededException |
                 TravelPolicyViolationException e) {

            throw new InvalidDataException(
                    e.getMessage()
            );
        }


        // -----------------------------------------------------
        // INSERT
        // -----------------------------------------------------

        travelRequestMapper.addTravelRequest(
                request
        );
    }


    // =========================================================
    // SEARCH
    // =========================================================

    @Override
    public Optional<TravelRequest> searchRequestById(
            String requestId,
            HttpSession session) {

        if (requestId == null ||
                requestId.isBlank()) {

            return Optional.empty();
        }

        requestId =
                requestId.toUpperCase();

        TravelRequest request =
                travelRequestMapper
                        .getTravelRequestById(
                                requestId
                        );

        if (request == null) {
            return Optional.empty();
        }


        if (!AuthorizationHelper
                .canAccessTravelRequest(
                        request,
                        userMapper,
                        session)) {

            return Optional.empty();
        }

        return Optional.of(request);
    }


    // =========================================================
    // UPDATE
    // =========================================================

    @Override
    public void updateTravelRequest(
            TravelRequest request,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidDataException,
            InvalidTravelDateException {

        if (request == null ||
                request.getRequestId() == null) {

            throw new TravelRequestNotFoundException(
                    "Travel request not found."
            );
        }


        TravelRequest existing =
                travelRequestMapper
                        .getTravelRequestById(
                                request.getRequestId()
                        );

        if (existing == null) {

            throw new TravelRequestNotFoundException(
                    "Travel request not found."
            );
        }


        if (!AuthorizationHelper
                .canAccessTravelRequest(
                        existing,
                        userMapper,
                        session)) {

            throw new AuthorizationException(
                    "Access Denied."
            );
        }


        if (!ValidationUtility.isValidTravelDates(
                request.getDepartureDate(),
                request.getReturnDate())) {

            throw new InvalidTravelDateException(
                    "Invalid travel dates."
            );
        }


        if (!ValidationUtility.isValidAmount(
                request.getEstimatedCost())) {

            throw new InvalidDataException(
                    "Estimated cost must be greater than zero."
            );
        }


        if (request.getPriority() < 1 ||
                request.getPriority() > 3) {

            throw new InvalidDataException(
                    "Priority must be 1, 2 or 3."
            );
        }


        // Preserve system-controlled data

        request.setRequestId(
                existing.getRequestId()
        );

        request.setEmployeeId(
                existing.getEmployeeId()
        );

        request.setRequestDate(
                existing.getRequestDate()
        );


        travelRequestMapper.updateTravelRequest(
                request
        );
    }


    // =========================================================
    // CANCEL
    // =========================================================

    @Override
    public void cancelTravel(
            String requestId,
            String reason,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException,
            InvalidDataException {

        if (requestId == null ||
                requestId.isBlank()) {

            throw new TravelRequestNotFoundException(
                    "Travel request not found."
            );
        }

        requestId =
                requestId.toUpperCase();


        TravelRequest request =
                travelRequestMapper
                        .getTravelRequestById(
                                requestId
                        );

        if (request == null) {

            throw new TravelRequestNotFoundException(
                    "Travel request not found."
            );
        }


        if (!AuthorizationHelper
                .canAccessTravelRequest(
                        request,
                        userMapper,
                        session)) {

            throw new AuthorizationException(
                    "Access Denied."
            );
        }


        if (reason == null ||
                reason.isBlank()) {

            throw new InvalidDataException(
                    "Cancellation reason is required."
            );
        }


        if (!request.cancel(reason)) {

            throw new InvalidTravelStatusException(
                    "Travel request cannot be cancelled."
            );
        }


        travelRequestMapper.updateTravelRequest(
                request
        );
    }


    // =========================================================
    // TRAVEL HISTORY
    // =========================================================

    @Override
    public List<TravelRequest> getTravelHistory(
            String employeeId,
            HttpSession session) {

        if (employeeId == null ||
                employeeId.isBlank()) {

            return List.of();
        }

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {
            return List.of();
        }

        employeeId =
                employeeId.toUpperCase();


        if (loginUser.getRole() == Role.ADMIN) {

            return travelRequestMapper
                    .getTravelRequestsByEmployee(
                            employeeId
                    );
        }


        if (loginUser.getRole() == Role.EMPLOYEE) {

            return travelRequestMapper
                    .getTravelRequestsByEmployee(
                            loginUser.getUserId()
                    );
        }


        if (loginUser.getRole() == Role.MANAGER) {

            List<String> employeeIds =
                    userMapper.getEmployeesByManager(
                            loginUser.getUserId()
                    );

            if (!employeeIds.contains(employeeId)) {
                return List.of();
            }

            return travelRequestMapper
                    .getTravelRequestsByEmployee(
                            employeeId
                    );
        }

        return List.of();
    }


    // =========================================================
    // VIEW ALL
    // =========================================================

    @Override
    public Collection<TravelRequest> getAllTravelRequests(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {
            return List.of();
        }


        if (loginUser.getRole() == Role.ADMIN) {

            return travelRequestMapper
                    .getAllTravelRequests();
        }


        if (loginUser.getRole() == Role.MANAGER) {

            List<String> employeeIds =
                    userMapper.getEmployeesByManager(
                            loginUser.getUserId()
                    );

            if (employeeIds.isEmpty()) {
                return List.of();
            }

            return travelRequestMapper
                    .getTravelRequestsByEmployees(
                            employeeIds
                    );
        }


        if (loginUser.getRole() == Role.EMPLOYEE) {

            return travelRequestMapper
                    .getTravelRequestsByEmployee(
                            loginUser.getUserId()
                    );
        }

        return List.of();
    }


    // =========================================================
    // MY REQUESTS
    // =========================================================

    @Override
    public List<TravelRequest> getMyTravelRequests(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {
            return List.of();
        }

        return travelRequestMapper
                .getTravelRequestsByEmployee(
                        loginUser.getUserId()
                );
    }
}