package com.crimsonlogic.corporatetravelmanagement.model.interfaces;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.policy.TravelPolicy;

public interface PolicyValidatable {
        boolean validatePolicy(TravelPolicy policy);
}
