package com.crimsonlogic.corporatetravelmanagement.service.policy;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.BudgetExceededException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelPolicyViolationException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.policy.TravelPolicy;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class TravelPolicyService implements ITravelPolicyService{

    private final Map<String, TravelPolicy> policies =
            new HashMap<>();

    public void addPolicy(
            TravelPolicy policy)
            throws InvalidDataException {

        if (policy == null ||
                policy.getPolicyId() == null) {

            throw new InvalidDataException(
                    "Travel policy cannot be null"
            );
        }

        String policyId =
                policy.getPolicyId().toUpperCase();

        policy.setPolicyId(policyId);

        if (policy.getDepartmentId() != null) {

            policy.setDepartmentId(
                    policy.getDepartmentId()
                            .toUpperCase()
            );
        }

        if (policies.containsKey(policyId)) {

            throw new InvalidDataException(
                    "Policy already exists with ID: "
                            + policyId
            );
        }

        policies.put(
                policyId,
                policy
        );
    }


    public Optional<TravelPolicy> searchPolicyById(
            String policyId) {

        if (policyId == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(
                policies.get(
                        policyId.toUpperCase()
                )
        );
    }


    public void validateTravelRequest(
            TravelRequest request,
            TravelPolicy policy)
            throws TravelPolicyViolationException,
            BudgetExceededException {

        if (request == null ||
                policy == null) {

            throw new TravelPolicyViolationException(
                    "Travel request or policy cannot be null"
            );
        }

        if (!policy.isActive()) {

            throw new TravelPolicyViolationException(
                    "Travel policy is inactive"
            );
        }

        if (!request.validatePolicy(policy)) {

            throw new BudgetExceededException(
                    "Estimated trip cost exceeds policy budget"
            );
        }
    }
}