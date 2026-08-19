package com.crimsonlogic.corporatetravelmanagement.controller.itinerary;

import com.crimsonlogic.corporatetravelmanagement.authorization.RequireRole;
import com.crimsonlogic.corporatetravelmanagement.enums.BookingStatus;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Itinerary;
import com.crimsonlogic.corporatetravelmanagement.service.booking.IBookingService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.IItineraryService;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/itinerary")
public class ItineraryController {

    private final IItineraryService itineraryService;

    private final IBookingService bookingService;


    // =========================================================
    // CONSTRUCTOR INJECTION
    // =========================================================

    public ItineraryController(
            IItineraryService itineraryService,
            IBookingService bookingService) {

        this.itineraryService =
                itineraryService;

        this.bookingService =
                bookingService;
    }


    // =========================================================
    // GENERATE ITINERARY FORM
    // =========================================================

    @GetMapping("/generate")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String generateForm(
            HttpSession session,
            Model model) {

        /*
         * getAllBookings(session) is already
         * ROLE BASED in BookingService.
         *
         * EMPLOYEE -> own bookings
         * MANAGER  -> reporting employees' bookings
         * ADMIN    -> all bookings
         */

        List<Booking> accessibleBookings =
                bookingService
                        .getAllBookings(session);


        /*
         * Only BOOKED bookings can be used
         * to generate an itinerary.
         */

        List<Booking> bookedBookings =
                accessibleBookings
                        .stream()
                        .filter(booking ->
                                booking.getBookingStatus()
                                        == BookingStatus.BOOKED)
                        .collect(Collectors.toList());


        /*
         * Remove duplicate request IDs.
         *
         * One travel request may have:
         *
         * FLIGHT
         * HOTEL
         * TRANSPORT
         *
         * Therefore we don't want the same
         * request ID appearing 3 times.
         */

        List<String> requestIds =
                bookedBookings
                        .stream()
                        .map(Booking::getRequestId)
                        .filter(requestId ->
                                requestId != null &&
                                        !requestId.isBlank())
                        .distinct()
                        .collect(Collectors.toList());


        model.addAttribute(
                "requestIds",
                requestIds
        );


        model.addAttribute(
                "bookedBookings",
                bookedBookings
        );


        return "itinerary/generate";
    }


    // =========================================================
    // GENERATE ITINERARY
    // =========================================================

    @PostMapping("/generate")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String generate(
            @RequestParam("requestId")
            String requestId,
            HttpSession session,
            Model model)
            throws InvalidDataException {

        Itinerary itinerary =
                itineraryService.generateItinerary(
                        requestId,
                        session
                );

        model.addAttribute(
                "itinerary",
                itinerary
        );

        return "itinerary/view";
    }


    // =========================================================
    // SEARCH ITINERARY FORM
    // =========================================================

    @GetMapping("/search")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String searchForm() {

        return "itinerary/search";
    }


    // =========================================================
    // SEARCH ITINERARY BY ID
    // =========================================================

    @GetMapping("/search/{itineraryId}")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String search(
            @PathVariable("itineraryId")
            String itineraryId,
            HttpSession session,
            Model model) {

        model.addAttribute(
                "itinerary",
                itineraryService
                        .searchItineraryById(
                                itineraryId,
                                session
                        )
                        .orElse(null)
        );

        return "itinerary/view";
    }


    // =========================================================
    // VIEW ITINERARY BY TRAVEL REQUEST
    // =========================================================

    @GetMapping("/request/{requestId}")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String byRequest(
            @PathVariable("requestId")
            String requestId,
            HttpSession session,
            Model model) {

        model.addAttribute(
                "itinerary",
                itineraryService
                        .findByRequestId(
                                requestId,
                                session
                        )
                        .orElse(null)
        );

        model.addAttribute(
                "requestId",
                requestId
        );

        return "itinerary/view";
    }


    // =========================================================
    // ALL ITINERARIES
    // ROLE BASED
    // =========================================================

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
                "itineraries",
                itineraryService
                        .getAllItineraries(
                                session
                        )
        );

        return "itinerary/list";
    }


    // =========================================================
    // VIEW ITINERARY
    // =========================================================

    @GetMapping("/view/{itineraryId}")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String view(
            @PathVariable("itineraryId")
            String itineraryId,
            HttpSession session,
            Model model) {

        model.addAttribute(
                "itinerary",
                itineraryService
                        .searchItineraryById(
                                itineraryId,
                                session
                        )
                        .orElse(null)
        );

        return "itinerary/view";
    }
}