package com.crimsonlogic.corporatetravelmanagement.service.booking;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking.BookingFailedException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking.BookingNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;

import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Optional;

public interface IBookingService {

    // =========================================================
    // CREATE BOOKING
    // =========================================================

    void createBooking(
            Booking booking,
            HttpSession session)
            throws InvalidDataException,
            BookingFailedException,
            TravelRequestNotFoundException,
            InvalidTravelStatusException;


    // =========================================================
    // SEARCH
    // =========================================================

    Optional<Booking> searchBookingById(
            String bookingId,
            HttpSession session);


    // =========================================================
    // CONFIRM AFTER SUCCESSFUL PAYMENT
    // =========================================================

    void confirmBooking(
            String bookingId,
            HttpSession session)
            throws BookingNotFoundException,
            BookingFailedException;


    // =========================================================
    // CANCEL
    // =========================================================

    void cancelBooking(
            String bookingId,
            String reason,
            HttpSession session)
            throws BookingNotFoundException,
            BookingFailedException,
            InvalidDataException;


    // =========================================================
    // BOOKINGS BY TRAVEL REQUEST
    // =========================================================

    List<Booking> getBookingsByRequestId(
            String requestId,
            HttpSession session);


    // =========================================================
    // ALL BOOKINGS - ROLE BASED
    // =========================================================

    List<Booking> getAllBookings(
            HttpSession session);


    // =========================================================
    // MY BOOKINGS
    // =========================================================

    List<Booking> getMyBookings(
            HttpSession session);


    // =========================================================
    // VENDOR BOOKINGS
    // =========================================================

    List<Booking> getBookingsByVendor(
            String vendorId,
            HttpSession session);
}