package com.crimsonlogic.corporatetravelmanagement.mapper;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Approval;

import java.util.List;

public interface ApprovalMapper {

    int addApproval(Approval approval);

    Approval getApprovalById(String approvalId);

    List<Approval> getAllApprovals();

    int updateApproval(Approval approval);

}
