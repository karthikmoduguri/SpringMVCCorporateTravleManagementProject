package com.crimsonlogic.corporatetravelmanagement.service.travel;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelDateException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import java.time.LocalDate;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TravelRequestService {

    private final Map<String, TravelRequest> travelRequests =
            new HashMap<>();


    // create a request after employee registered
    public void createTravelRequest(TravelRequest request) throws InvalidDataException, InvalidTravelDateException {

        if (request == null || request.getRequestId() == null) {
            throw new InvalidDataException(
                    "Travel request details cannot be null"
            );
        }


        String requestId = request.getRequestId().toUpperCase();

        String employeeId = request.getEmployeeId().toUpperCase();

        request.setRequestId(requestId);
        request.setEmployeeId(employeeId);

        if (travelRequests.containsKey(requestId)) {

            throw new InvalidDataException(
                    "Travel request already exists with ID: "
                            + requestId
            );
        }

        validateTravelDates(request);

        travelRequests.put(requestId, request
        );
    }

    // date validation
    private void validateTravelDates(TravelRequest request)
            throws InvalidTravelDateException {

        if (request.getDepartureDate() == null ||
                request.getReturnDate() == null) {

            throw new InvalidTravelDateException(
                    "Departure date and return date are required"
            );
        }


        if (request.getDepartureDate()
                .isBefore(LocalDate.now())) {

            throw new InvalidTravelDateException(
                    "Departure date cannot be in the past"
            );
        }


        if (request.getReturnDate()
                .isBefore(
                        request.getDepartureDate()
                )) {

            throw new InvalidTravelDateException(
                    "Return date cannot be before departure date"
            );
        }
    }


    // OPTIONAL SEARCH
    public Optional<TravelRequest> searchRequestById(
            String requestId) {

        if (requestId == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(
                travelRequests.get(
                        requestId.toUpperCase()
                )
        );
    }


    // CANCEL
    public void cancelTravel(
            String requestId,
            String reason)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException {

        requestId =
                requestId.toUpperCase();


        TravelRequest request =
                travelRequests.get(requestId);


        if (request == null) {

            throw new TravelRequestNotFoundException(
                    "Travel request not found with ID: "
                            + requestId
            );
        }


        if (!request.cancel(reason)) {

            throw new InvalidTravelStatusException(
                    "Travel request cannot be cancelled in status: "
                            + request.getStatus()
            );
        }
    }


    // EMPLOYEE TRAVEL HISTORY
    public List<TravelRequest> getTravelHistory(
            String employeeId) {

        return travelRequests.values()
                .stream()
                .filter(request ->
                        request.getEmployeeId()
                                .equalsIgnoreCase(
                                        employeeId
                                ))
                .toList();
    }


    public Collection<TravelRequest>
    getAllTravelRequests() {

        return travelRequests.values();
    }


    public Map<String, TravelRequest>
    getTravelRequestMap() {

        return travelRequests;
    }
}