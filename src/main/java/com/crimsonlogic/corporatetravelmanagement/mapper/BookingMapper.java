package com.crimsonlogic.corporatetravelmanagement.mapper;

import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.FlightBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.HotelBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.TransportBooking;

import java.util.List;

public interface BookingMapper {

    // =========================================================
    // CREATE BOOKING
    // =========================================================

    int addFlightBooking(
            FlightBooking booking);

    int addHotelBooking(
            HotelBooking booking);

    int addTransportBooking(
            TransportBooking booking);


    // =========================================================
    // SEARCH
    // =========================================================

    Booking getBookingById(
            String bookingId);


    // =========================================================
    // ALL BOOKINGS
    // =========================================================

    List<Booking> getAllBookings();


    // =========================================================
    // BOOKINGS BY EMPLOYEE
    // =========================================================

    List<Booking> getBookingsByEmployee(
            String employeeId);


    // =========================================================
    // BOOKINGS BY TRAVEL REQUEST
    // =========================================================

    List<Booking> getBookingsByRequestId(
            String requestId);


    // =========================================================
    // BOOKINGS BY MULTIPLE EMPLOYEES
    // =========================================================

    List<Booking> getBookingsByEmployees(
            List<String> employeeIds);


    // =========================================================
    // UPDATE
    // =========================================================

    int updateBooking(
            Booking booking);


    // =========================================================
    // CANCEL
    // =========================================================

    int cancelBooking(
            String bookingId);
}