package com.crimsonlogic.corporatetravelmanagement.service.booking;

import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationException;
import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationHelper;

import com.crimsonlogic.corporatetravelmanagement.enums.BookingStatus;
import com.crimsonlogic.corporatetravelmanagement.enums.BookingType;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.enums.TravelRequestStatus;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking.BookingFailedException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking.BookingNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;

import com.crimsonlogic.corporatetravelmanagement.mapper.BookingMapper;
import com.crimsonlogic.corporatetravelmanagement.mapper.TravelRequestMapper;
import com.crimsonlogic.corporatetravelmanagement.mapper.UserMapper;

import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.FlightBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.HotelBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.TransportBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;
import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService implements IBookingService {

    private final BookingMapper bookingMapper;
    private final TravelRequestMapper travelRequestMapper;
    private final UserMapper userMapper;

    public BookingService(
            BookingMapper bookingMapper,
            TravelRequestMapper travelRequestMapper,
            UserMapper userMapper) {

        this.bookingMapper = bookingMapper;
        this.travelRequestMapper = travelRequestMapper;
        this.userMapper = userMapper;
    }


    // =========================================================
    // CREATE BOOKING
    // =========================================================

    @Override
    public void createBooking(
            Booking booking,
            HttpSession session)
            throws InvalidDataException,
            BookingFailedException,
            TravelRequestNotFoundException,
            InvalidTravelStatusException {

        if (booking == null) {

            throw new InvalidDataException(
                    "Booking details cannot be null."
            );
        }


        // =====================================================
        // BOOKING ID
        // =====================================================

        if (booking.getBookingId() == null ||
                booking.getBookingId().isBlank()) {

            booking.setBookingId(
                    IdGenerator.generateBookingId()
            );
        }

        booking.setBookingId(
                booking.getBookingId().toUpperCase()
        );


        if (!ValidationUtility.isValidId(
                booking.getBookingId())) {

            throw new InvalidDataException(
                    "Invalid booking ID."
            );
        }


        // =====================================================
        // TRAVEL REQUEST ID
        // =====================================================

        if (booking.getRequestId() == null ||
                booking.getRequestId().isBlank()) {

            throw new InvalidDataException(
                    "Travel Request ID is required."
            );
        }

        booking.setRequestId(
                booking.getRequestId().toUpperCase()
        );


        if (!ValidationUtility.isValidId(
                booking.getRequestId())) {

            throw new InvalidDataException(
                    "Invalid Travel Request ID."
            );
        }


        // =====================================================
        // DUPLICATE BOOKING
        // =====================================================

        if (bookingMapper.getBookingById(
                booking.getBookingId()) != null) {

            throw new BookingFailedException(
                    "Booking already exists with ID : "
                            + booking.getBookingId()
            );
        }


        // =====================================================
        // TRAVEL REQUEST
        // =====================================================

        TravelRequest request =
                travelRequestMapper.getTravelRequestById(
                        booking.getRequestId()
                );

        if (request == null) {

            throw new TravelRequestNotFoundException(
                    "Travel request not found."
            );
        }


        // =====================================================
        // AUTHORIZATION
        // =====================================================

        if (!AuthorizationHelper.canAccessTravelRequest(
                request,
                userMapper,
                session)) {

            throw new AuthorizationException(
                    "Access Denied."
            );
        }


        // =====================================================
        // TRAVEL STATUS
        // =====================================================

        if (request.getStatus()
                != TravelRequestStatus.APPROVED) {

            throw new InvalidTravelStatusException(
                    "Booking is allowed only for approved travel requests."
            );
        }


        // =====================================================
        // TYPE SPECIFIC PREPARATION
        // =====================================================

        if (booking instanceof FlightBooking) {

            prepareFlightBooking(
                    (FlightBooking) booking
            );

        } else if (booking instanceof HotelBooking) {

            prepareHotelBooking(
                    (HotelBooking) booking
            );

        } else if (booking instanceof TransportBooking) {

            prepareTransportBooking(
                    (TransportBooking) booking
            );

        } else {

            throw new InvalidDataException(
                    "Unsupported booking type."
            );
        }


        // =====================================================
        // CALCULATE COST
        // =====================================================

        double calculatedCost =
                booking.calculateCost();

        if (!ValidationUtility.isValidAmount(
                calculatedCost)) {

            throw new InvalidDataException(
                    "Booking cost must be greater than zero."
            );
        }

        booking.setBookingCost(
                calculatedCost
        );


        // =====================================================
        // BOOKING DATE
        // =====================================================

        if (booking.getBookingDate() == null) {

            booking.setBookingDate(
                    LocalDateTime.now()
            );
        }


        // =====================================================
        // PAYMENT PENDING
        // =====================================================

        booking.setBookingStatus(
                BookingStatus.PENDING_PAYMENT
        );


        // =====================================================
        // INSERT
        // =====================================================

        if (booking instanceof FlightBooking) {

            int result =
                    bookingMapper.addFlightBooking(
                            (FlightBooking) booking
                    );

            if (result <= 0) {

                throw new BookingFailedException(
                        "Failed to create flight booking."
                );
            }

        } else if (booking instanceof HotelBooking) {

            int result =
                    bookingMapper.addHotelBooking(
                            (HotelBooking) booking
                    );

            if (result <= 0) {

                throw new BookingFailedException(
                        "Failed to create hotel booking."
                );
            }

        } else if (booking instanceof TransportBooking) {

            int result =
                    bookingMapper.addTransportBooking(
                            (TransportBooking) booking
                    );

            if (result <= 0) {

                throw new BookingFailedException(
                        "Failed to create transport booking."
                );
            }
        }
    }


    // =========================================================
    // PREPARE FLIGHT
    // =========================================================

    private void prepareFlightBooking(
            FlightBooking booking)
            throws InvalidDataException {

        // IMPORTANT:
        // Spring MVC uses the default constructor while
        // binding @ModelAttribute.
        // Therefore bookingType must be set here.

        booking.setBookingType(
                BookingType.FLIGHT
        );


        if (booking.getAirline() == null ||
                booking.getAirline().isBlank()) {

            throw new InvalidDataException(
                    "Airline is required."
            );
        }

        booking.setAirline(
                booking.getAirline().trim()
        );


        // =====================================================
        // AUTO GENERATE FLIGHT NUMBER
        // =====================================================

        booking.setFlightNumber(
                generateFlightNumber(
                        booking.getAirline()
                )
        );


        if (booking.getSource() == null ||
                booking.getSource().isBlank()) {

            throw new InvalidDataException(
                    "Source is required."
            );
        }

        booking.setSource(
                booking.getSource().trim()
        );


        if (booking.getDestination() == null ||
                booking.getDestination().isBlank()) {

            throw new InvalidDataException(
                    "Destination is required."
            );
        }

        booking.setDestination(
                booking.getDestination().trim()
        );


        // =====================================================
        // DATE / TIME VALIDATION
        // =====================================================

        if (booking.getDepartureTime() == null) {

            throw new InvalidDataException(
                    "Departure time is required."
            );
        }

        if (booking.getArrivalTime() == null) {

            throw new InvalidDataException(
                    "Arrival time is required."
            );
        }

        if (!booking.getArrivalTime()
                .isAfter(
                        booking.getDepartureTime()
                )) {

            throw new InvalidDataException(
                    "Arrival time must be after departure time."
            );
        }


        // =====================================================
        // TRAVEL CLASS
        // =====================================================

        if (booking.getTravelClass() == null ||
                booking.getTravelClass().isBlank()) {

            throw new InvalidDataException(
                    "Travel class is required."
            );
        }

        booking.setTravelClass(
                booking.getTravelClass().trim()
        );


        // =====================================================
        // SEAT
        // =====================================================

        if (booking.getSeatNumber() == null ||
                booking.getSeatNumber().isBlank()) {

            throw new InvalidDataException(
                    "Seat number is required."
            );
        }

        booking.setSeatNumber(
                booking.getSeatNumber()
                        .trim()
                        .toUpperCase()
        );


        // =====================================================
        // COST
        // =====================================================

        if (!ValidationUtility.isValidAmount(
                booking.getBookingCost())) {

            throw new InvalidDataException(
                    "Flight cost must be greater than zero."
            );
        }
    }


    // =========================================================
    // PREPARE HOTEL
    // =========================================================

    private void prepareHotelBooking(
            HotelBooking booking)
            throws InvalidDataException {

        // IMPORTANT
        booking.setBookingType(
                BookingType.HOTEL
        );


        if (booking.getHotelName() == null ||
                booking.getHotelName().isBlank()) {

            throw new InvalidDataException(
                    "Hotel name is required."
            );
        }

        booking.setHotelName(
                booking.getHotelName().trim()
        );


        if (booking.getLocation() == null ||
                booking.getLocation().isBlank()) {

            throw new InvalidDataException(
                    "Hotel location is required."
            );
        }

        booking.setLocation(
                booking.getLocation().trim()
        );


        if (booking.getCheckInDate() == null) {

            throw new InvalidDataException(
                    "Check-in date is required."
            );
        }


        if (booking.getCheckOutDate() == null) {

            throw new InvalidDataException(
                    "Check-out date is required."
            );
        }


        if (!booking.getCheckOutDate()
                .isAfter(
                        booking.getCheckInDate()
                )) {

            throw new InvalidDataException(
                    "Check-out date must be after check-in date."
            );
        }


        if (booking.getRoomType() == null ||
                booking.getRoomType().isBlank()) {

            throw new InvalidDataException(
                    "Room type is required."
            );
        }

        booking.setRoomType(
                booking.getRoomType().trim()
        );


        if (booking.getNumberOfRooms() <= 0) {

            throw new InvalidDataException(
                    "Number of rooms must be greater than zero."
            );
        }


        if (!ValidationUtility.isValidAmount(
                booking.getCostPerNight())) {

            throw new InvalidDataException(
                    "Cost per night must be greater than zero."
            );
        }
    }


    // =========================================================
    // PREPARE TRANSPORT
    // =========================================================

    private void prepareTransportBooking(
            TransportBooking booking)
            throws InvalidDataException {

        // IMPORTANT
        booking.setBookingType(
                BookingType.TRANSPORT
        );


        if (booking.getTransportType() == null ||
                booking.getTransportType().isBlank()) {

            throw new InvalidDataException(
                    "Transport type is required."
            );
        }

        booking.setTransportType(
                booking.getTransportType().trim()
        );


        if (booking.getProviderName() == null ||
                booking.getProviderName().isBlank()) {

            throw new InvalidDataException(
                    "Provider name is required."
            );
        }

        booking.setProviderName(
                booking.getProviderName().trim()
        );


        if (booking.getPickupLocation() == null ||
                booking.getPickupLocation().isBlank()) {

            throw new InvalidDataException(
                    "Pickup location is required."
            );
        }

        booking.setPickupLocation(
                booking.getPickupLocation().trim()
        );


        if (booking.getDropLocation() == null ||
                booking.getDropLocation().isBlank()) {

            throw new InvalidDataException(
                    "Drop location is required."
            );
        }

        booking.setDropLocation(
                booking.getDropLocation().trim()
        );


        if (booking.getPickupTime() == null) {

            throw new InvalidDataException(
                    "Pickup time is required."
            );
        }


        if (booking.getVehicleNumber() == null ||
                booking.getVehicleNumber().isBlank()) {

            throw new InvalidDataException(
                    "Vehicle number is required."
            );
        }

        booking.setVehicleNumber(
                booking.getVehicleNumber()
                        .trim()
                        .toUpperCase()
        );


        if (!ValidationUtility.isValidAmount(
                booking.getDistance())) {

            throw new InvalidDataException(
                    "Distance must be greater than zero."
            );
        }


        if (!ValidationUtility.isValidAmount(
                booking.getCostPerKm())) {

            throw new InvalidDataException(
                    "Cost per KM must be greater than zero."
            );
        }
    }


    // =========================================================
    // FLIGHT NUMBER GENERATOR
    // =========================================================

    private String generateFlightNumber(
            String airline) {

        String code =
                getAirlineCode(airline);

        return IdGenerator.generateFlightNumber(
                code
        );
    }


    // =========================================================
    // AIRLINE CODE
    // =========================================================

    private String getAirlineCode(
            String airline) {

        String value =
                airline.trim()
                        .toLowerCase();

        return switch (value) {

            case "indigo",
                    "indigo airlines" ->
                    "6E";

            case "air india" ->
                    "AI";

            case "spicejet" ->
                    "SG";

            case "vistara" ->
                    "UK";

            case "akasa air" ->
                    "QP";

            case "air india express" ->
                    "IX";

            default ->
                    "CT";
        };
    }


    // =========================================================
    // SEARCH BOOKING
    // =========================================================

    @Override
    public Optional<Booking> searchBookingById(
            String bookingId,
            HttpSession session) {

        if (bookingId == null ||
                bookingId.isBlank()) {

            return Optional.empty();
        }

        bookingId =
                bookingId.toUpperCase();

        if (!ValidationUtility.isValidId(
                bookingId)) {

            return Optional.empty();
        }

        Booking booking =
                bookingMapper.getBookingById(
                        bookingId
                );

        if (booking == null) {

            return Optional.empty();
        }

        TravelRequest request =
                travelRequestMapper
                        .getTravelRequestById(
                                booking.getRequestId()
                        );

        if (request == null) {

            return Optional.empty();
        }

        if (!AuthorizationHelper
                .canAccessTravelRequest(
                        request,
                        userMapper,
                        session)) {

            return Optional.empty();
        }

        return Optional.of(booking);
    }


    // =========================================================
    // CONFIRM BOOKING
    // PAYMENT SUCCESS -> BOOKED
    // =========================================================

    @Override
    public void confirmBooking(
            String bookingId,
            HttpSession session)
            throws BookingNotFoundException,
            BookingFailedException {

        if (bookingId == null ||
                bookingId.isBlank()) {

            throw new BookingNotFoundException(
                    "Booking ID is required."
            );
        }

        bookingId =
                bookingId.toUpperCase();

        if (!ValidationUtility.isValidId(
                bookingId)) {

            throw new BookingNotFoundException(
                    "Invalid booking ID."
            );
        }

        Booking booking =
                bookingMapper.getBookingById(
                        bookingId
                );

        if (booking == null) {

            throw new BookingNotFoundException(
                    "Booking not found with ID : "
                            + bookingId
            );
        }

        TravelRequest request =
                travelRequestMapper
                        .getTravelRequestById(
                                booking.getRequestId()
                        );

        if (request == null) {

            throw new BookingFailedException(
                    "Associated travel request not found."
            );
        }

        if (!AuthorizationHelper
                .canAccessTravelRequest(
                        request,
                        userMapper,
                        session)) {

            throw new AuthorizationException(
                    "Access Denied."
            );
        }

        if (booking.getBookingStatus()
                != BookingStatus.PENDING_PAYMENT) {

            throw new BookingFailedException(
                    "Booking is not awaiting payment."
            );
        }

        booking.setBookingStatus(
                BookingStatus.BOOKED
        );

        int result =
                bookingMapper.updateBooking(
                        booking
                );

        if (result <= 0) {

            throw new BookingFailedException(
                    "Failed to confirm booking."
            );
        }
    }


    // =========================================================
    // CANCEL BOOKING
    // =========================================================

    @Override
    public void cancelBooking(
            String bookingId,
            String reason,
            HttpSession session)
            throws BookingNotFoundException,
            BookingFailedException,
            InvalidDataException {

        if (bookingId == null ||
                bookingId.isBlank()) {

            throw new BookingNotFoundException(
                    "Booking ID is required."
            );
        }

        bookingId =
                bookingId.toUpperCase();

        if (!ValidationUtility.isValidId(
                bookingId)) {

            throw new BookingNotFoundException(
                    "Invalid booking ID."
            );
        }

        if (reason == null ||
                reason.isBlank()) {

            throw new InvalidDataException(
                    "Cancellation reason is required."
            );
        }

        Booking booking =
                bookingMapper.getBookingById(
                        bookingId
                );

        if (booking == null) {

            throw new BookingNotFoundException(
                    "Booking not found with ID : "
                            + bookingId
            );
        }

        TravelRequest request =
                travelRequestMapper
                        .getTravelRequestById(
                                booking.getRequestId()
                        );

        if (request == null) {

            throw new BookingFailedException(
                    "Associated travel request not found."
            );
        }

        if (!AuthorizationHelper
                .canAccessTravelRequest(
                        request,
                        userMapper,
                        session)) {

            throw new AuthorizationException(
                    "Access Denied."
            );
        }

        if (!booking.cancel(reason)) {

            throw new BookingFailedException(
                    "Booking cannot be cancelled."
            );
        }

        int result =
                bookingMapper.updateBooking(
                        booking
                );

        if (result <= 0) {

            throw new BookingFailedException(
                    "Failed to cancel booking."
            );
        }
    }


    // =========================================================
    // BOOKINGS BY TRAVEL REQUEST
    // =========================================================

    @Override
    public List<Booking> getBookingsByRequestId(
            String requestId,
            HttpSession session) {

        if (requestId == null ||
                requestId.isBlank()) {

            return List.of();
        }

        requestId =
                requestId.toUpperCase();

        if (!ValidationUtility.isValidId(
                requestId)) {

            return List.of();
        }

        TravelRequest request =
                travelRequestMapper
                        .getTravelRequestById(
                                requestId
                        );

        if (request == null) {

            return List.of();
        }

        if (!AuthorizationHelper
                .canAccessTravelRequest(
                        request,
                        userMapper,
                        session)) {

            return List.of();
        }

        return bookingMapper
                .getBookingsByRequestId(
                        requestId
                );
    }


    // =========================================================
    // ALL BOOKINGS
    // =========================================================

    @Override
    public List<Booking> getAllBookings(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager.getCurrentUser(session);

        if (loginUser == null) {
            return Collections.emptyList();
        }

        Role role = loginUser.getRole();

        // =====================================================
        // EMPLOYEE
        // =====================================================

        if (role == Role.EMPLOYEE) {

            return bookingMapper.getBookingsByEmployee(
                    loginUser.getUserId()
            );
        }

        // =====================================================
        // MANAGER
        // =====================================================

        if (role == Role.MANAGER) {

            List<String> employeeIds =
                    userMapper.getEmployeesByManager(
                            loginUser.getUserId()
                    );

            if (employeeIds == null ||
                    employeeIds.isEmpty()) {

                return Collections.emptyList();
            }

            return bookingMapper.getBookingsByEmployees(
                    employeeIds
            );
        }

        // =====================================================
        // ADMIN
        // =====================================================

        if (role == Role.ADMIN) {

            return bookingMapper.getAllBookings();
        }

        return Collections.emptyList();
    }


    // =========================================================
    // MY BOOKINGS
    // =========================================================

    @Override
    public List<Booking> getMyBookings(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {

            return List.of();
        }

        return bookingMapper
                .getBookingsByEmployee(
                        loginUser.getUserId()
                );
    }


    // =========================================================
    // BOOKINGS BY VENDOR
    // =========================================================

    @Override
    public List<Booking> getBookingsByVendor(
            String vendorId,
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null ||
                vendorId == null ||
                vendorId.isBlank()) {

            return List.of();
        }

        if (loginUser.getRole()
                != Role.ADMIN) {

            return List.of();
        }

        return bookingMapper
                .getAllBookings()
                .stream()
                .filter(booking ->
                        booking.getVendorId() != null
                                &&
                                booking.getVendorId()
                                        .equalsIgnoreCase(
                                                vendorId
                                        )
                )
                .toList();
    }
}