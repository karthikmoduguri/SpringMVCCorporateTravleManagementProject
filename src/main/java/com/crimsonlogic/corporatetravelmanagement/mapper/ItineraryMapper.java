package com.crimsonlogic.corporatetravelmanagement.mapper;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Itinerary;

import java.util.List;

public interface ItineraryMapper {

    // =========================================================
    // CREATE
    // =========================================================

    int addItinerary(Itinerary itinerary);


    // =========================================================
    // SEARCH BY ID
    // =========================================================

    Itinerary getItineraryById(
            String itineraryId);


    // =========================================================
    // SEARCH BY TRAVEL REQUEST
    // =========================================================

    Itinerary getItineraryByRequestId(
            String requestId);


    // =========================================================
    // ALL
    // =========================================================

    List<Itinerary> getAllItineraries();


    // =========================================================
    // UPDATE
    // =========================================================

    int updateItinerary(
            Itinerary itinerary);


}