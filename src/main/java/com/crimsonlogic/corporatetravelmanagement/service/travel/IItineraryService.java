package com.crimsonlogic.corporatetravelmanagement.service.travel;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Itinerary;

import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Optional;

public interface IItineraryService {

    // =========================================================
    // GENERATE ITINERARY
    // =========================================================

    Itinerary generateItinerary(
            String requestId,
            HttpSession session)
            throws InvalidDataException;


    // =========================================================
    // SEARCH BY ITINERARY ID
    // =========================================================

    Optional<Itinerary> searchItineraryById(
            String itineraryId,
            HttpSession session);


    // =========================================================
    // FIND BY TRAVEL REQUEST
    // =========================================================

    Optional<Itinerary> findByRequestId(
            String requestId,
            HttpSession session);


    // =========================================================
    // ROLE BASED ALL ITINERARIES
    // =========================================================

    List<Itinerary> getAllItineraries(
            HttpSession session);
}