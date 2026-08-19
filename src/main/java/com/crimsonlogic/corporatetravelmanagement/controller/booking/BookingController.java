package com.crimsonlogic.corporatetravelmanagement.controller.booking;


import com.crimsonlogic.corporatetravelmanagement.authorization.RequireRole;

import com.crimsonlogic.corporatetravelmanagement.enums.Role;

import com.crimsonlogic.corporatetravelmanagement.enums.TravelRequestStatus;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking.BookingFailedException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking.BookingNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;

import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.FlightBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.HotelBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.TransportBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import com.crimsonlogic.corporatetravelmanagement.service.booking.IBookingService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.TravelRequestService;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.List;


@Controller
@RequestMapping("/booking")
public class BookingController {


    private final IBookingService bookingService;

    private final TravelRequestService travelRequestService;


    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public BookingController(
            IBookingService bookingService,
            TravelRequestService travelRequestService) {

        this.bookingService =
                bookingService;

        this.travelRequestService =
                travelRequestService;
    }




    // =====================================================
// BOOKING MANAGEMENT HOME
// =====================================================

    @GetMapping("/menu")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String bookingHome(
            HttpSession session,
            Model model) {

        List<TravelRequest> travelRequests =
                travelRequestService
                        .getMyTravelRequests(session)
                        .stream()
                        .filter(request ->
                                request.getStatus()
                                        == TravelRequestStatus.APPROVED)
                        .toList();

        model.addAttribute(
                "travelRequests",
                travelRequests
        );

        return "booking/index";
    }
    // =====================================================
    // FLIGHT FORM
    // =====================================================

    @GetMapping("/flight/add")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String flightForm(

            @RequestParam(
                    value = "requestId",
                    required = false
            )
            String requestId,

            HttpSession session,

            Model model) {


        FlightBooking booking =
                new FlightBooking();


        // -------------------------------------------------
        // PRESELECT REQUEST IF PROVIDED
        // -------------------------------------------------

        if (requestId != null &&
                !requestId.isBlank()) {

            booking.setRequestId(
                    requestId.toUpperCase()
            );
        }


        // -------------------------------------------------
        // LOAD TRAVEL REQUESTS
        // -------------------------------------------------

        Collection<TravelRequest>
                travelRequests =
                travelRequestService
                        .getMyTravelRequests(session);


        model.addAttribute(
                "travelRequests",
                travelRequests
        );


        model.addAttribute(
                "booking",
                booking
        );


        return "booking/flight-add";
    }


    // =====================================================
    // CREATE FLIGHT BOOKING
    // =====================================================

    @PostMapping("/flight/add")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String addFlight(

            @ModelAttribute("booking")
            FlightBooking booking,

            HttpSession session)

            throws InvalidDataException,
            InvalidTravelStatusException,
            BookingFailedException,
            TravelRequestNotFoundException {


        bookingService.createBooking(
                booking,
                session
        );


        return "redirect:/booking/list";
    }


    // =====================================================
    // HOTEL FORM
    // =====================================================

    @GetMapping("/hotel/add")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String hotelForm(

            @RequestParam(
                    value = "requestId",
                    required = false
            )
            String requestId,

            HttpSession session,

            Model model) {


        HotelBooking booking =
                new HotelBooking();


        if (requestId != null &&
                !requestId.isBlank()) {

            booking.setRequestId(
                    requestId.toUpperCase()
            );
        }


        Collection<TravelRequest>
                travelRequests =
                travelRequestService
                        .getMyTravelRequests(session);


        model.addAttribute(
                "travelRequests",
                travelRequests
        );


        model.addAttribute(
                "booking",
                booking
        );


        return "booking/hotel-add";
    }


    // =====================================================
    // CREATE HOTEL BOOKING
    // =====================================================

    @PostMapping("/hotel/add")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String addHotel(

            @ModelAttribute("booking")
            HotelBooking booking,

            HttpSession session)

            throws InvalidDataException,
            InvalidTravelStatusException,
            BookingFailedException,
            TravelRequestNotFoundException {


        bookingService.createBooking(
                booking,
                session
        );


        return "redirect:/booking/list";
    }


    // =====================================================
    // TRANSPORT FORM
    // =====================================================

    @GetMapping("/transport/add")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String transportForm(

            @RequestParam(
                    value = "requestId",
                    required = false
            )
            String requestId,

            HttpSession session,

            Model model) {


        TransportBooking booking =
                new TransportBooking();


        if (requestId != null &&
                !requestId.isBlank()) {

            booking.setRequestId(
                    requestId.toUpperCase()
            );
        }


        Collection<TravelRequest>
                travelRequests =
                travelRequestService
                        .getMyTravelRequests(session);


        model.addAttribute(
                "travelRequests",
                travelRequests
        );


        model.addAttribute(
                "booking",
                booking
        );


        return "booking/transport-add";
    }


    // =====================================================
    // CREATE TRANSPORT BOOKING
    // =====================================================

    @PostMapping("/transport/add")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String addTransport(

            @ModelAttribute("booking")
            TransportBooking booking,

            HttpSession session)

            throws InvalidDataException,
            InvalidTravelStatusException,
            BookingFailedException,
            TravelRequestNotFoundException {


        bookingService.createBooking(
                booking,
                session
        );


        return "redirect:/booking/list";
    }


    // =====================================================
    // ALL BOOKINGS
    // =====================================================

    @GetMapping("/list")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String list(

            HttpSession session,

            Model model) {


        model.addAttribute(
                "bookings",
                bookingService
                        .getAllBookings(session)
        );


        return "booking/list";
    }


    // =====================================================
    // MY BOOKINGS
    // =====================================================

    @GetMapping("/my")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String myBookings(

            HttpSession session,

            Model model) {


        model.addAttribute(
                "bookings",
                bookingService
                        .getMyBookings(session)
        );


        return "booking/list";
    }


    // =====================================================
    // VIEW BOOKING
    // =====================================================

    @GetMapping("/view/{bookingId}")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String view(

            @PathVariable
            String bookingId,

            HttpSession session,

            Model model) {


        Booking booking =
                bookingService
                        .searchBookingById(
                                bookingId,
                                session
                        )
                        .orElse(null);


        model.addAttribute(
                "booking",
                booking
        );


        return "booking/view";
    }


    // =====================================================
    // BOOKINGS BY TRAVEL REQUEST
    // =====================================================

    @GetMapping("/request/{requestId}")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String byRequest(

            @PathVariable
            String requestId,

            HttpSession session,

            Model model) {


        model.addAttribute(
                "bookings",
                bookingService
                        .getBookingsByRequestId(
                                requestId,
                                session
                        )
        );


        model.addAttribute(
                "requestId",
                requestId
        );


        return "booking/list";
    }


    // =====================================================
    // CONFIRM BOOKING
    // PAYMENT SUCCESS -> BOOKED
    // =====================================================

    @PostMapping("/confirm/{bookingId}")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String confirm(

            @PathVariable
            String bookingId,

            HttpSession session)

            throws BookingNotFoundException,
            BookingFailedException {


        bookingService.confirmBooking(
                bookingId,
                session
        );


        return "redirect:/booking/view/"
                + bookingId;
    }


    // =====================================================
    // CANCEL BOOKING
    // =====================================================

    @PostMapping("/cancel/{bookingId}")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String cancel(

            @PathVariable
            String bookingId,

            @RequestParam("reason")
            String reason,

            HttpSession session)

            throws BookingNotFoundException,
            BookingFailedException,
            InvalidDataException {


        bookingService.cancelBooking(
                bookingId,
                reason,
                session
        );


        return "redirect:/booking/view/"
                + bookingId;
    }
}