package com.crimsonlogic.corporatetravelmanagement.mapper;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.policy.TravelPolicy;

import java.util.List;

public interface TravelPolicyMapper {

    int addPolicy(TravelPolicy policy);

    TravelPolicy getPolicyByDepartment(
            String departmentId);

    List<TravelPolicy> getAllPolicies();

    int updatePolicy(
            TravelPolicy policy);

}