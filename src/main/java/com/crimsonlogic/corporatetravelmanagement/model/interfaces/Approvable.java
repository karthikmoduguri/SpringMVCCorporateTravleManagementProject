package com.crimsonlogic.corporatetravelmanagement.model.interfaces;

public interface Approvable {

    void approve(String approverId, String remarks);

    void reject(String approverId, String remarks);
}
