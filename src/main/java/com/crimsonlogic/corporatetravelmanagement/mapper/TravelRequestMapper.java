package com.crimsonlogic.corporatetravelmanagement.mapper;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import java.util.List;

public interface TravelRequestMapper {

    List<TravelRequest> getTravelRequestsByEmployee(
            String employeeId);

    int addTravelRequest(TravelRequest travelRequest);

    TravelRequest getTravelRequestById(String requestId);

    List<TravelRequest> getAllTravelRequests();

    List<TravelRequest> getTravelRequestsByEmployees(
            List<String> employeeIds);

    int updateTravelRequest(TravelRequest travelRequest);

    int cancelTravelRequest(String requestId);

}