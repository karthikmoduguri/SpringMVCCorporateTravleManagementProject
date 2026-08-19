package com.crimsonlogic.corporatetravelmanagement.service.travel;

import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationException;
import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationHelper;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.enums.TravelRequestStatus;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.mapper.ApprovalMapper;
import com.crimsonlogic.corporatetravelmanagement.mapper.TravelRequestMapper;
import com.crimsonlogic.corporatetravelmanagement.mapper.UserMapper;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Approval;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;
import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApprovalService
        implements IApprovalService {

    private final ApprovalMapper approvalMapper;

    private final TravelRequestMapper travelRequestMapper;

    private final UserMapper userMapper;


    public ApprovalService(
            ApprovalMapper approvalMapper,
            TravelRequestMapper travelRequestMapper,
            UserMapper userMapper) {

        this.approvalMapper =
                approvalMapper;

        this.travelRequestMapper =
                travelRequestMapper;

        this.userMapper =
                userMapper;
    }


    // =====================================================
    // SUBMIT FOR APPROVAL
    // =====================================================

    @Override
    public void submitForApproval(
            String requestId,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException {

        // -----------------------------------------
        // VALIDATE REQUEST ID
        // -----------------------------------------

        if (!ValidationUtility.isValidId(requestId)) {

            throw new IllegalArgumentException(
                    "Invalid travel request ID."
            );
        }


        // -----------------------------------------
        // CURRENT USER
        // -----------------------------------------

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(
                        session
                );

        if (loginUser == null) {

            throw new AuthorizationException(
                    "User is not logged in."
            );
        }


        // -----------------------------------------
        // GET TRAVEL REQUEST
        // -----------------------------------------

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


        // -----------------------------------------
        // AUTHORIZATION
        // -----------------------------------------

        if (!AuthorizationHelper
                .canAccessTravelRequest(
                        request,
                        userMapper,
                        session)) {

            throw new AuthorizationException(
                    "Access Denied."
            );
        }


        // -----------------------------------------
        // STATUS
        // -----------------------------------------

        if (request.getStatus()
                != TravelRequestStatus.PENDING) {

            throw new InvalidTravelStatusException(
                    "Only pending travel requests "
                            + "can be submitted for approval."
            );
        }


        // -----------------------------------------
        // GET EMPLOYEE
        // -----------------------------------------

        Employee employee =
                userMapper.getEmployeeById(
                        request.getEmployeeId()
                );

        if (employee == null) {

            throw new TravelRequestNotFoundException(
                    "Employee not found."
            );
        }


        // -----------------------------------------
        // MANAGER CHECK
        // -----------------------------------------

        String approverId =
                employee.getManagerId();

        if (approverId == null ||
                approverId.isBlank()) {

            throw new InvalidTravelStatusException(
                    "Employee does not have "
                            + "an assigned manager."
            );
        }


        // -----------------------------------------
        // DUPLICATE APPROVAL CHECK
        // -----------------------------------------

        boolean alreadyPending =
                approvalMapper
                        .getAllApprovals()
                        .stream()
                        .anyMatch(
                                approval ->
                                        approval
                                                .getRequestId()
                                                .equalsIgnoreCase(
                                                        requestId)
                                                &&
                                                approval.isPending()
                        );

        if (alreadyPending) {

            throw new InvalidTravelStatusException(
                    "Travel request is already "
                            + "submitted for approval."
            );
        }


        // -----------------------------------------
        // CREATE APPROVAL
        // -----------------------------------------

        Approval approval =
                new Approval(
                        IdGenerator
                                .generateApprovalId(),

                        request.getRequestId(),

                        approverId,

                        request.getPriority(),

                        LocalDateTime.now()
                );


        approvalMapper.addApproval(
                approval
        );
    }


    // =====================================================
    // APPROVE
    // =====================================================

    @Override
    public void approveRequest(
            String requestId,
            String remarks,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException {

        validateManagerOrAdmin(session);


        validateRequestId(requestId);


        TravelRequest request =
                getTravelRequest(requestId);


        authorizeRequest(
                request,
                session
        );


        validatePendingRequest(
                request
        );


        Approval approval =
                findPendingApproval(
                        requestId
                );

        if (approval == null) {

            throw new InvalidTravelStatusException(
                    "Pending approval not found."
            );
        }


        approval.approve(
                remarks
        );

        approvalMapper.updateApproval(
                approval
        );


        LoginUser loginUser =
                WebSessionManager.getCurrentUser(
                        session
                );


        request.approve(
                loginUser.getUserId(),
                remarks
        );


        travelRequestMapper.updateTravelRequest(
                request
        );
    }


    // =====================================================
    // REJECT
    // =====================================================

    @Override
    public void rejectRequest(
            String requestId,
            String remarks,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException {

        validateManagerOrAdmin(session);


        validateRequestId(requestId);


        TravelRequest request =
                getTravelRequest(requestId);


        authorizeRequest(
                request,
                session
        );


        validatePendingRequest(
                request
        );


        Approval approval =
                findPendingApproval(
                        requestId
                );

        if (approval == null) {

            throw new InvalidTravelStatusException(
                    "Pending approval not found."
            );
        }


        approval.reject(
                remarks
        );

        approvalMapper.updateApproval(
                approval
        );


        LoginUser loginUser =
                WebSessionManager.getCurrentUser(
                        session
                );


        request.reject(
                loginUser.getUserId(),
                remarks
        );


        travelRequestMapper.updateTravelRequest(
                request
        );
    }


    // =====================================================
    // PENDING APPROVALS
    // =====================================================

    @Override
    public List<Approval> getPendingApprovals(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(
                        session
                );

        if (loginUser == null) {
            return List.of();
        }


        return approvalMapper
                .getAllApprovals()
                .stream()
                .filter(Approval::isPending)
                .filter(approval -> {

                    TravelRequest request =
                            travelRequestMapper
                                    .getTravelRequestById(
                                            approval
                                                    .getRequestId()
                                    );

                    if (request == null) {
                        return false;
                    }

                    return AuthorizationHelper
                            .canAccessTravelRequest(
                                    request,
                                    userMapper,
                                    session
                            );
                })
                .sorted()
                .toList();
    }


    // =====================================================
    // APPROVAL HISTORY
    // =====================================================

    @Override
    public List<Approval> getApprovalHistory(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(
                        session
                );

        if (loginUser == null) {
            return List.of();
        }


        return approvalMapper
                .getAllApprovals()
                .stream()
                .filter(approval -> {

                    TravelRequest request =
                            travelRequestMapper
                                    .getTravelRequestById(
                                            approval
                                                    .getRequestId()
                                    );

                    if (request == null) {
                        return false;
                    }

                    return AuthorizationHelper
                            .canAccessTravelRequest(
                                    request,
                                    userMapper,
                                    session
                            );
                })
                .sorted()
                .toList();
    }


    // =====================================================
    // HELPER METHODS
    // =====================================================

    private void validateRequestId(
            String requestId) {

        if (!ValidationUtility
                .isValidId(requestId)) {

            throw new IllegalArgumentException(
                    "Invalid travel request ID."
            );
        }
    }


    private TravelRequest getTravelRequest(
            String requestId)
            throws TravelRequestNotFoundException {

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

        return request;
    }


    private void authorizeRequest(
            TravelRequest request,
            HttpSession session) {

        if (!AuthorizationHelper
                .canAccessTravelRequest(
                        request,
                        userMapper,
                        session)) {

            throw new AuthorizationException(
                    "Access Denied."
            );
        }
    }


    private void validatePendingRequest(
            TravelRequest request)
            throws InvalidTravelStatusException {

        if (request.getStatus()
                != TravelRequestStatus.PENDING) {

            throw new InvalidTravelStatusException(
                    "Only pending requests "
                            + "can be processed."
            );
        }
    }


    private Approval findPendingApproval(
            String requestId) {

        return approvalMapper
                .getAllApprovals()
                .stream()
                .filter(Approval::isPending)
                .filter(
                        approval ->
                                approval
                                        .getRequestId()
                                        .equalsIgnoreCase(
                                                requestId)
                )
                .findFirst()
                .orElse(null);
    }


    private void validateManagerOrAdmin(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(
                        session
                );

        if (loginUser == null) {

            throw new AuthorizationException(
                    "User is not logged in."
            );
        }

        Role role =
                loginUser.getRole();

        if (role != Role.MANAGER &&
                role != Role.ADMIN) {

            throw new AuthorizationException(
                    "Only managers or administrators "
                            + "can perform this action."
            );
        }
    }
}