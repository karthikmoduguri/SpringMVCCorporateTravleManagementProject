package com.crimsonlogic.corporatetravelmanagement.service.travel;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelDateException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import javax.servlet.http.HttpSession;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface ITravelRequestService {

    // CREATE
    void createTravelRequest(
            TravelRequest request)
            throws InvalidDataException,
            InvalidTravelDateException;


    // SEARCH
    Optional<TravelRequest> searchRequestById(
            String requestId,
            HttpSession session);


    // UPDATE
    void updateTravelRequest(
            TravelRequest request,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidDataException,
            InvalidTravelDateException;


    // CANCEL
    void cancelTravel(
            String requestId,
            String reason,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException,
            InvalidDataException;


    // HISTORY
    List<TravelRequest> getTravelHistory(
            String employeeId,
            HttpSession session);


    // VIEW ALL
    Collection<TravelRequest> getAllTravelRequests(
            HttpSession session);


    // MY REQUESTS
    List<TravelRequest> getMyTravelRequests(
            HttpSession session);
}