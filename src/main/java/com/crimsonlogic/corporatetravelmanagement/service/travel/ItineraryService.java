package com.crimsonlogic.corporatetravelmanagement.service.travel;

import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationException;
import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationHelper;

import com.crimsonlogic.corporatetravelmanagement.enums.BookingStatus;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;

import com.crimsonlogic.corporatetravelmanagement.mapper.ItineraryMapper;
import com.crimsonlogic.corporatetravelmanagement.mapper.TravelRequestMapper;
import com.crimsonlogic.corporatetravelmanagement.mapper.UserMapper;

import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Itinerary;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import com.crimsonlogic.corporatetravelmanagement.service.booking.IBookingService;

import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;
import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ItineraryService
        implements IItineraryService {


    private final ItineraryMapper itineraryMapper;

    private final TravelRequestMapper travelRequestMapper;

    private final UserMapper userMapper;

    private final IBookingService bookingService;


    // =========================================================
    // CONSTRUCTOR INJECTION
    // =========================================================

    public ItineraryService(
            ItineraryMapper itineraryMapper,
            TravelRequestMapper travelRequestMapper,
            UserMapper userMapper,
            IBookingService bookingService) {

        this.itineraryMapper =
                itineraryMapper;

        this.travelRequestMapper =
                travelRequestMapper;

        this.userMapper =
                userMapper;

        this.bookingService =
                bookingService;
    }


    // =========================================================
    // GENERATE ITINERARY
    // =========================================================

    @Override
    public Itinerary generateItinerary(
            String requestId,
            HttpSession session)
            throws InvalidDataException {


        // -----------------------------------------------------
        // LOGIN CHECK
        // -----------------------------------------------------

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {

            throw new AuthorizationException(
                    "User is not logged in."
            );
        }


        // -----------------------------------------------------
        // REQUEST ID VALIDATION
        // -----------------------------------------------------

        if (requestId == null ||
                requestId.isBlank()) {

            throw new InvalidDataException(
                    "Travel Request ID is required."
            );
        }

        requestId =
                requestId.trim()
                        .toUpperCase();


        if (!ValidationUtility.isValidId(
                requestId)) {

            throw new InvalidDataException(
                    "Invalid Travel Request ID."
            );
        }


        // -----------------------------------------------------
        // GET TRAVEL REQUEST
        // -----------------------------------------------------

        TravelRequest request =
                travelRequestMapper
                        .getTravelRequestById(
                                requestId
                        );


        if (request == null) {

            throw new InvalidDataException(
                    "Travel request not found."
            );
        }


        // -----------------------------------------------------
        // AUTHORIZATION
        // -----------------------------------------------------

        if (!AuthorizationHelper
                .canAccessTravelRequest(
                        request,
                        userMapper,
                        session)) {

            throw new AuthorizationException(
                    "Access Denied."
            );
        }


        // -----------------------------------------------------
        // CHECK EXISTING ITINERARY
        // -----------------------------------------------------

        Itinerary existing =
                itineraryMapper
                        .getItineraryByRequestId(
                                requestId
                        );

        if (existing != null) {

            throw new InvalidDataException(
                    "Itinerary already exists for travel request "
                            + requestId
            );
        }


        // -----------------------------------------------------
        // GET BOOKINGS
        // -----------------------------------------------------

        List<Booking> bookings =
                bookingService
                        .getBookingsByRequestId(
                                requestId,
                                session
                        );


        if (bookings == null ||
                bookings.isEmpty()) {

            throw new InvalidDataException(
                    "No bookings available for this travel request."
            );
        }


        // -----------------------------------------------------
        // PAYMENT / BOOKING STATUS CHECK
        // -----------------------------------------------------

        boolean hasPendingPayment =
                bookings.stream()
                        .anyMatch(booking ->
                                booking.getBookingStatus()
                                        == BookingStatus.PENDING_PAYMENT
                        );


        if (hasPendingPayment) {

            throw new InvalidDataException(
                    "Itinerary can be generated only after all bookings are confirmed."
            );
        }


        // -----------------------------------------------------
        // GENERATE ITINERARY ID
        // -----------------------------------------------------

        String itineraryId =
                IdGenerator.generateItineraryId();


        if (!ValidationUtility.isValidId(
                itineraryId)) {

            throw new InvalidDataException(
                    "Failed to generate valid itinerary ID."
            );
        }


        // -----------------------------------------------------
        // CREATE ITINERARY
        // -----------------------------------------------------

        Itinerary itinerary =
                new Itinerary(
                        itineraryId,
                        requestId,
                        LocalDateTime.now()
                );


        // -----------------------------------------------------
        // ADD BOOKING SEGMENTS
        // -----------------------------------------------------

        bookings.forEach(
                itinerary::addSegment
        );


        // -----------------------------------------------------
        // INSERT
        // -----------------------------------------------------

        int result =
                itineraryMapper.addItinerary(
                        itinerary
                );


        if (result <= 0) {

            throw new InvalidDataException(
                    "Failed to generate itinerary."
            );
        }


        return itinerary;
    }


    // =========================================================
    // SEARCH ITINERARY BY ID
    // =========================================================

    @Override
    public Optional<Itinerary> searchItineraryById(
            String itineraryId,
            HttpSession session) {


        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {

            return Optional.empty();
        }


        if (itineraryId == null ||
                itineraryId.isBlank()) {

            return Optional.empty();
        }


        itineraryId =
                itineraryId.trim()
                        .toUpperCase();


        if (!ValidationUtility.isValidId(
                itineraryId)) {

            return Optional.empty();
        }


        Itinerary itinerary =
                itineraryMapper
                        .getItineraryById(
                                itineraryId
                        );


        if (itinerary == null) {

            return Optional.empty();
        }


        // -----------------------------------------------------
        // AUTHORIZATION THROUGH REQUEST
        // -----------------------------------------------------

        TravelRequest request =
                travelRequestMapper
                        .getTravelRequestById(
                                itinerary.getRequestId()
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


        // -----------------------------------------------------
        // LOAD BOOKING SEGMENTS
        // -----------------------------------------------------

        List<Booking> bookings =
                bookingService
                        .getBookingsByRequestId(
                                itinerary.getRequestId(),
                                session
                        );


        if (bookings != null) {

            itinerary.setSegments(
                    bookings
            );
        }


        return Optional.of(itinerary);
    }


    // =========================================================
    // FIND BY REQUEST ID
    // =========================================================

    @Override
    public Optional<Itinerary> findByRequestId(
            String requestId,
            HttpSession session) {


        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {

            return Optional.empty();
        }


        if (requestId == null ||
                requestId.isBlank()) {

            return Optional.empty();
        }


        requestId =
                requestId.trim()
                        .toUpperCase();


        if (!ValidationUtility.isValidId(
                requestId)) {

            return Optional.empty();
        }


        TravelRequest request =
                travelRequestMapper
                        .getTravelRequestById(
                                requestId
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


        Itinerary itinerary =
                itineraryMapper
                        .getItineraryByRequestId(
                                requestId
                        );


        if (itinerary == null) {

            return Optional.empty();
        }


        List<Booking> bookings =
                bookingService
                        .getBookingsByRequestId(
                                requestId,
                                session
                        );


        if (bookings != null) {

            itinerary.setSegments(
                    bookings
            );
        }


        return Optional.of(itinerary);
    }


    // =========================================================
    // ROLE BASED ALL ITINERARIES
    // =========================================================

    @Override
    public List<Itinerary> getAllItineraries(
            HttpSession session) {


        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {

            return Collections.emptyList();
        }


        Role role =
                loginUser.getRole();


        // =====================================================
        // ADMIN
        // =====================================================

        if (role == Role.ADMIN) {

            return loadItineraries(
                    itineraryMapper
                            .getAllItineraries(),
                    session
            );
        }


        // =====================================================
        // EMPLOYEE
        // =====================================================

        if (role == Role.EMPLOYEE) {

            List<Itinerary> all =
                    itineraryMapper
                            .getAllItineraries();

            return all.stream()
                    .filter(itinerary ->
                            isOwnRequest(
                                    itinerary,
                                    loginUser,
                                    session
                            ))
                    .map(itinerary ->
                            loadSegments(
                                    itinerary,
                                    session
                            ))
                    .collect(Collectors.toList());
        }


        // =====================================================
        // MANAGER
        // =====================================================

        if (role == Role.MANAGER) {

            List<String> employeeIds =
                    userMapper
                            .getEmployeesByManager(
                                    loginUser.getUserId()
                            );


            if (employeeIds == null ||
                    employeeIds.isEmpty()) {

                return Collections.emptyList();
            }


            List<Itinerary> all =
                    itineraryMapper
                            .getAllItineraries();


            return all.stream()
                    .filter(itinerary ->
                            isManagerEmployeeRequest(
                                    itinerary,
                                    employeeIds
                            ))
                    .map(itinerary ->
                            loadSegments(
                                    itinerary,
                                    session
                            ))
                    .collect(Collectors.toList());
        }


        return Collections.emptyList();
    }


    // =========================================================
    // CHECK EMPLOYEE OWN REQUEST
    // =========================================================

    private boolean isOwnRequest(
            Itinerary itinerary,
            LoginUser loginUser,
            HttpSession session) {


        TravelRequest request =
                travelRequestMapper
                        .getTravelRequestById(
                                itinerary.getRequestId()
                        );


        if (request == null) {

            return false;
        }


        return request.getEmployeeId()
                .equalsIgnoreCase(
                        loginUser.getUserId()
                );
    }


    // =========================================================
    // CHECK MANAGER EMPLOYEE REQUEST
    // =========================================================

    private boolean isManagerEmployeeRequest(
            Itinerary itinerary,
            List<String> employeeIds) {


        TravelRequest request =
                travelRequestMapper
                        .getTravelRequestById(
                                itinerary.getRequestId()
                        );


        if (request == null ||
                request.getEmployeeId() == null) {

            return false;
        }


        return employeeIds.stream()
                .anyMatch(employeeId ->
                        employeeId.equalsIgnoreCase(
                                request.getEmployeeId()
                        ));
    }


    // =========================================================
    // LOAD ITINERARIES
    // =========================================================

    private List<Itinerary> loadItineraries(
            List<Itinerary> itineraries,
            HttpSession session) {


        if (itineraries == null ||
                itineraries.isEmpty()) {

            return Collections.emptyList();
        }


        return itineraries.stream()
                .map(itinerary ->
                        loadSegments(
                                itinerary,
                                session
                        ))
                .collect(Collectors.toList());
    }


    // =========================================================
    // LOAD BOOKING SEGMENTS
    // =========================================================

    private Itinerary loadSegments(
            Itinerary itinerary,
            HttpSession session) {


        List<Booking> bookings =
                bookingService
                        .getBookingsByRequestId(
                                itinerary.getRequestId(),
                                session
                        );


        if (bookings != null) {

            itinerary.setSegments(
                    bookings
            );
        }


        return itinerary;
    }
}