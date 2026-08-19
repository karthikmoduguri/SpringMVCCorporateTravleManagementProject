package com.crimsonlogic.corporatetravelmanagement.service.travel;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Approval;

import javax.servlet.http.HttpSession;
import java.util.List;

public interface IApprovalService {

    void submitForApproval(
            String requestId,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException;

    void approveRequest(
            String requestId,
            String remarks,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException;

    void rejectRequest(
            String requestId,
            String remarks,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException;

    List<Approval> getPendingApprovals(
            HttpSession session);

    List<Approval> getApprovalHistory(
            HttpSession session);
}