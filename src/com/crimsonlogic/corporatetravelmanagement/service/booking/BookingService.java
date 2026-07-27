package com.crimsonlogic.corporatetravelmanagement.service.booking;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking.BookingFailedException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking.BookingNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;
import com.crimsonlogic.corporatetravelmanagement.service.travel.TravelRequestService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class BookingService {

    private final List<Booking> bookings =
            new ArrayList<>();


    // Book Flight/hotel/transport
    // Runtime polymorphism
    public void createBooking(
            Booking booking,
            TravelRequestService travelRequestService)
            throws BookingFailedException,
            TravelRequestNotFoundException,
            InvalidTravelStatusException {

        if (booking == null ||
                booking.getBookingId() == null) {

            throw new BookingFailedException(
                    "Booking details cannot be null"
            );
        }

        boolean duplicate =
                bookings.stream()
                        .anyMatch(existingBooking -> existingBooking
                                        .getBookingId()
                                        .equalsIgnoreCase(
                                                booking.getBookingId()
                                        ));

        if (duplicate) {

            throw new BookingFailedException(
                    "Booking already exists with ID: "
                            + booking.getBookingId()
            );
        }

        var travelRequest =
                travelRequestService
                        .searchRequestById(booking.getRequestId()
                        )
                        .orElseThrow(() -> new TravelRequestNotFoundException(
                                        "Travel request not found with ID: "
                                                + booking.getRequestId()
                                ));

        if (!"APPROVED".equalsIgnoreCase(
                travelRequest.getStatus())) {
            throw new InvalidTravelStatusException(
                    "Booking is allowed only for approved travel requests"
            );
        }


        // Runtime polymorphism
        boolean booked = booking.book();

        if (!booked) {
            throw new BookingFailedException(
                    "Booking could not be completed"
            );
        }
        bookings.add(booking);
    }


    // OPTIONAL
    public Optional<Booking> searchBookingById(
            String bookingId) {

        return bookings.stream()
                .filter(booking ->
                        booking.getBookingId()
                                .equalsIgnoreCase(bookingId))
                .findFirst();
    }

    // Cancel booking
    public void cancelBooking(
            String bookingId,
            String reason)
            throws BookingNotFoundException,
            BookingFailedException {
        Booking booking =
                searchBookingById(bookingId)
                        .orElseThrow(() -> new BookingNotFoundException(
                                        "Booking not found with ID: "
                                                + bookingId
                                ));

        boolean cancelled = booking.cancel(reason);

        if (!cancelled) {
            throw new BookingFailedException(
                    "Booking is already cancelled"
            );
        }
    }


    // Used in generating itinerary
    public List<Booking> getBookingsByRequestId(
            String requestId) {
        return bookings.stream()
                .filter(booking -> booking.getRequestId()
                                .equalsIgnoreCase(requestId))
                .toList();
    }

    public List<Booking> getBookingsByVendor(
            String vendorId) {

        return bookings.stream()
                .filter(booking -> booking.getVendorId()
                                .equalsIgnoreCase(vendorId))
                .toList();
    }


    // stream task latest booking
    public Optional<Booking> getLatestBooking() {

        return bookings.stream()
                .max(
                        Comparator.comparing(Booking::getBookingDate
                        )
                );
    }

    public List<Booking> getAllBookings() {

        return new ArrayList<>(bookings);
    }
}