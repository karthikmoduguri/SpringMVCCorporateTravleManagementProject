package com.crimsonlogic.corporatetravelmanagement.service.policy;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.BudgetExceededException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelPolicyViolationException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.policy.TravelPolicy;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import java.util.Optional;

public interface ITravelPolicyService {

    void addPolicy(
            TravelPolicy policy)
            throws InvalidDataException;

    Optional<TravelPolicy> searchPolicyById(
            String policyId);

    void validateTravelRequest(
            TravelRequest request,
            TravelPolicy policy)
            throws TravelPolicyViolationException,
            BudgetExceededException;
}