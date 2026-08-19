package com.crimsonlogic.corporatetravelmanagement.mapper;


import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Reimbursement;

import java.util.List;

public interface ReimbursementMapper {

    int addReimbursement(Reimbursement reimbursement);

    Reimbursement getReimbursementById(String reimbursementId);

    List<Reimbursement> getAllReimbursements();

    List<Reimbursement> getReimbursementsByEmployee(
            String employeeId);

    List<Reimbursement> getReimbursementsByEmployees(
            List<String> employeeIds);

    int updateReimbursement(Reimbursement reimbursement);

}