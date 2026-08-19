package com.crimsonlogic.corporatetravelmanagement.model.implementations.travel;

import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Itinerary {

    private String itineraryId;
    private String requestId;

    private LocalDateTime generatedDate;

    private List<Booking> segments;

    public Itinerary() {
        this.segments = new ArrayList<>();
    }

    public Itinerary(String itineraryId,
                     String requestId,
                     LocalDateTime generatedDate) {

        this.itineraryId = itineraryId;
        this.requestId = requestId;
        this.generatedDate = generatedDate;

        this.segments = new ArrayList<>();
    }

    public void addSegment(Booking booking) {

        if (booking != null) {
            segments.add(booking);
        }
    }

    public boolean removeSegment(String bookingId) {

        return segments.removeIf(
                booking ->
                        booking.getBookingId()
                                .equalsIgnoreCase(bookingId)
        );
    }

    public String generateSummary() {

        return "Itinerary ID: " + itineraryId +
                ", Request ID: " + requestId +
                ", Total Segments: " + segments.size();
    }

    public String getItineraryId() {
        return itineraryId;
    }

    public void setItineraryId(String itineraryId) {
        this.itineraryId = itineraryId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public LocalDateTime getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(LocalDateTime generatedDate) {
        this.generatedDate = generatedDate;
    }

    public List<Booking> getSegments() {
        return segments;
    }

    public void setSegments(List<Booking> segments) {

        this.segments =
                segments != null
                        ? segments
                        : new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Itinerary{" +
                "itineraryId='" + itineraryId + '\'' +
                ", requestId='" + requestId + '\'' +
                ", generatedDate=" + generatedDate +
                ", segments=" + segments +
                '}';
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof Itinerary itinerary)) {
            return false;
        }

        return Objects.equals(itineraryId, itinerary.itineraryId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itineraryId);
    }
}
