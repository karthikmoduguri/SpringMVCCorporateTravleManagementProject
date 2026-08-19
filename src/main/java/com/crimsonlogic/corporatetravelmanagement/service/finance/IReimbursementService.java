package com.crimsonlogic.corporatetravelmanagement.service.finance;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.InvalidExpenseException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.ReimbursementException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Reimbursement;

import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Optional;

public interface IReimbursementService {

    void createReimbursement(
            Reimbursement reimbursement,
            HttpSession session)
            throws ReimbursementException;

    Optional<Reimbursement> searchReimbursementById(
            String reimbursementId,
            HttpSession session);

    List<Reimbursement> getAllReimbursements(
            HttpSession session);

    List<Reimbursement> getMyReimbursements(
            HttpSession session);

    void processReimbursement(
            String reimbursementId,
            double approvedAmount,
            String paymentMode,
            HttpSession session)
            throws ReimbursementException,
            InvalidExpenseException;
}