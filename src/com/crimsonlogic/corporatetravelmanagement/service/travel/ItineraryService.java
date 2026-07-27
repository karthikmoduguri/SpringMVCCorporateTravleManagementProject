package com.crimsonlogic.corporatetravelmanagement.service.travel;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Itinerary;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ItineraryService {

    private final Map<String, Itinerary> itineraries =
            new HashMap<>();


    public Itinerary generateItinerary(
            String itineraryId,
            String requestId,
            List<Booking> bookings)
            throws InvalidDataException {

        if (itineraryId == null ||
                requestId == null) {

            throw new InvalidDataException(
                    "Itinerary ID and Request ID are required"
            );
        }


        if (itineraries.containsKey(itineraryId)) {

            throw new InvalidDataException(
                    "Itinerary already exists with ID: "
                            + itineraryId
            );
        }


        Itinerary itinerary =
                new Itinerary(
                        itineraryId,
                        requestId,
                        LocalDateTime.now()
                );


        if (bookings != null) {

            bookings.forEach(
                    itinerary::addSegment
            );
        }


        itineraries.put(
                itineraryId,
                itinerary
        );

        return itinerary;
    }


    // OPTIONAL
    public Optional<Itinerary> searchItineraryById(
            String itineraryId) {

        return Optional.ofNullable(
                itineraries.get(itineraryId)
        );
    }


    public Optional<Itinerary> findByRequestId(
            String requestId) {

        return itineraries.values()
                .stream()
                .filter(itinerary ->
                        itinerary.getRequestId()
                                .equalsIgnoreCase(requestId))
                .findFirst();
    }


    public List<Itinerary> getAllItineraries() {

        return new ArrayList<>(
                itineraries.values()
        );
    }
}