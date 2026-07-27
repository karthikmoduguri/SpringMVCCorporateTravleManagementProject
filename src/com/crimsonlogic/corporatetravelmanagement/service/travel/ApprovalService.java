package com.crimsonlogic.corporatetravelmanagement.service.travel;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Approval;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class ApprovalService {

    private final PriorityQueue<Approval> approvalQueue =
            new PriorityQueue<>();

    private final List<Approval> approvalHistory =
            new ArrayList<>();


    // SUBMIT
    public void submitForApproval(Approval approval)
            throws InvalidTravelStatusException {

        if (approval == null) {

            throw new InvalidTravelStatusException(
                    "Approval details cannot be null"
            );
        }


        approval.setApprovalId(
                approval.getApprovalId().toUpperCase()
        );

        approval.setRequestId(
                approval.getRequestId().toUpperCase()
        );

        approval.setApproverId(
                approval.getApproverId().toUpperCase()
        );


        boolean alreadySubmitted =
                approvalQueue.stream()
                        .anyMatch(existing ->
                                existing.getRequestId()
                                        .equalsIgnoreCase(
                                                approval.getRequestId()
                                        ));


        if (alreadySubmitted) {

            throw new InvalidTravelStatusException(
                    "Request is already submitted for approval"
            );
        }


        approvalQueue.offer(approval);
    }


    // APPROVE
    public void approveRequest(
            String requestId,
            String approverId,
            String remarks,
            TravelRequestService travelRequestService)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException {

        requestId = requestId.toUpperCase();
        approverId = approverId.toUpperCase();


        TravelRequest request =
                travelRequestService
                        .searchRequestById(requestId)
                        .orElseThrow(() ->
                                new TravelRequestNotFoundException(
                                        "Travel request not found"
                                ));


        if (!"PENDING".equalsIgnoreCase(
                request.getStatus())) {

            throw new InvalidTravelStatusException(
                    "Only pending requests can be approved"
            );
        }


        Approval approval =
                findPendingApproval(requestId);


        if (approval == null) {

            throw new InvalidTravelStatusException(
                    "No pending approval found"
            );
        }


        if (!approval.getApproverId()
                .equalsIgnoreCase(approverId)) {

            throw new InvalidTravelStatusException(
                    "Approval is assigned to approver: "
                            + approval.getApproverId()
            );
        }


        approval.approve(remarks);

        approvalQueue.remove(approval);
        approvalHistory.add(approval);

        request.approve(
                approverId,
                remarks
        );
    }


    // REJECT
    public void rejectRequest(
            String requestId,
            String approverId,
            String remarks,
            TravelRequestService travelRequestService)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException {

        requestId = requestId.toUpperCase();
        approverId = approverId.toUpperCase();


        TravelRequest request =
                travelRequestService
                        .searchRequestById(requestId)
                        .orElseThrow(() ->
                                new TravelRequestNotFoundException(
                                        "Travel request not found"
                                ));


        if (!"PENDING".equalsIgnoreCase(
                request.getStatus())) {

            throw new InvalidTravelStatusException(
                    "Only pending requests can be rejected"
            );
        }


        Approval approval =
                findPendingApproval(requestId);


        if (approval == null) {

            throw new InvalidTravelStatusException(
                    "No pending approval found"
            );
        }


        if (!approval.getApproverId()
                .equalsIgnoreCase(approverId)) {

            throw new InvalidTravelStatusException(
                    "Approval is assigned to approver: "
                            + approval.getApproverId()
            );
        }


        approval.reject(remarks);

        approvalQueue.remove(approval);
        approvalHistory.add(approval);

        request.reject(
                approverId,
                remarks
        );
    }


    private Approval findPendingApproval(
            String requestId) {

        return approvalQueue.stream()
                .filter(approval ->
                        approval.getRequestId()
                                .equalsIgnoreCase(
                                        requestId
                                ))
                .filter(Approval::isPending)
                .findFirst()
                .orElse(null);
    }


    public List<Approval> getPendingApprovals() {

        return approvalQueue.stream()
                .filter(Approval::isPending)
                .sorted()
                .toList();
    }


    public List<Approval> getApprovalHistory() {

        return new ArrayList<>(
                approvalHistory
        );
    }
}