package com.crimsonlogic.corporatetravelmanagement.utility.booking;

import com.crimsonlogic.corporatetravelmanagement.enums.BookingStatus;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.SessionManager;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.FlightBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.HotelBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.TransportBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Itinerary;
import com.crimsonlogic.corporatetravelmanagement.service.booking.BookingService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.ItineraryService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.TravelRequestService;
import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import com.crimsonlogic.corporatetravelmanagement.utility.common.TablePrinter;
import com.crimsonlogic.corporatetravelmanagement.utility.common.PaginationUtility;
public class BookingUtility {

    private final BookingService bookingService;
    private final TravelRequestService travelRequestService;
    private final ItineraryService itineraryService;

    public BookingUtility(
            BookingService bookingService,
            TravelRequestService travelRequestService,
            ItineraryService itineraryService) {

        this.bookingService = bookingService;
        this.travelRequestService = travelRequestService;
        this.itineraryService = itineraryService;
    }


    // =========================================================
    // BOOKING MANAGEMENT MENU
    // =========================================================

    public void bookingMenu() {

        int choice;

        do {

            System.out.println(
                    "\n========== BOOKING & ITINERARY MANAGEMENT =========="
            );

            System.out.println("1. Book Flight");
            System.out.println("2. Book Hotel");
            System.out.println("3. Book Transport");
            System.out.println("4. Search Booking");
            System.out.println("5. View All Bookings");
            System.out.println("6. View Bookings By Travel Request");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Generate Itinerary");
            System.out.println("9. View Itinerary");
            System.out.println("0. Back");

            choice =
                    InputUtility.readInt(
                            "Enter choice: "
                    );

            switch (choice) {

//                case 1 -> bookFlight();
//
//                case 2 -> bookHotel();
//
//                case 3 -> bookTransport();

//                case 4 -> searchBooking();
//
//                case 5 -> viewAllBookings();
//
//                case 6 -> viewBookingsByRequest();

                case 7 -> cancelBooking();

//                case 8 -> generateItinerary();

//                case 9 -> viewItinerary();

                case 0 ->
                        System.out.println(
                                "Returning to Main Menu..."
                        );

                default ->
                        System.out.println(
                                "Invalid choice."
                        );
            }

        } while (choice != 0);
    }


    // =========================================================
    // BOOK FLIGHT
    // =========================================================

//    public void bookFlight() {
//
//        try {
//
//            // =================================================
//            // AUTO-GENERATE BOOKING ID
//            // =================================================
//
//            String bookingId =
//                    IdGenerator.generateBookingId();
//
//            System.out.println(
//                    "Generated Booking ID : "
//                            + bookingId
//            );
//
//
//            // =================================================
//            // TRAVEL REQUEST
//            // =================================================
//
//            String requestId =
//                    InputUtility.readString(
//                            "Enter Travel Request ID: "
//                    ).toUpperCase();
//
//
//            // =================================================
//            // VENDOR
//            // =================================================
//
//            String vendorId =
//                    InputUtility.readString(
//                            "Enter Vendor ID: "
//                    ).toUpperCase();
//
//
//            String airline =
//                    InputUtility.readString(
//                            "Enter Airline: "
//                    );
//
//
//            String flightNumber =
//                    InputUtility.readString(
//                            "Enter Flight Number: "
//                    ).toUpperCase();
//
//
//            String source =
//                    InputUtility.readString(
//                            "Enter Source: "
//                    );
//
//
//            String destination =
//                    InputUtility.readString(
//                            "Enter Destination: "
//                    );
//
//
//            LocalDateTime departureTime =
//                    InputUtility.readDateTime(
//                            "Enter Departure Date and Time"
//                    );
//
//
//            LocalDateTime arrivalTime =
//                    InputUtility.readDateTime(
//                            "Enter Arrival Date and Time"
//                    );
//
//
//            String travelClass =
//                    InputUtility.readString(
//                            "Enter Travel Class: "
//                    );
//
//
//            String seatNumber =
//                    InputUtility.readString(
//                            "Enter Seat Number: "
//                    ).toUpperCase();
//
//
//            double bookingCost =
//                    InputUtility.readDouble(
//                            "Enter Flight Cost: "
//                    );
//
//
//            // =================================================
//            // VALIDATION
//            // =================================================
//
//            if (!ValidationUtility.isValidId(
//                    bookingId)) {
//
//                System.out.println(
//                        "Generated Booking ID is invalid."
//                );
//
//                return;
//            }
//
//
//            if (!ValidationUtility.isValidId(
//                    requestId)) {
//
//                System.out.println(
//                        "Invalid Travel Request ID."
//                );
//
//                return;
//            }
//
//
//            if (travelRequestService
//                    .searchRequestById(requestId)
//                    .isEmpty()) {
//
//                System.out.println(
//                        "Travel request not found."
//                );
//
//                return;
//            }
//
//
//            if (!ValidationUtility.isValidAmount(
//                    bookingCost)) {
//
//                System.out.println(
//                        "Flight cost must be greater than zero."
//                );
//
//                return;
//            }
//
//
//            if (arrivalTime.isBefore(
//                    departureTime)
//                    ||
//                    arrivalTime.isEqual(
//                            departureTime)) {
//
//                System.out.println(
//                        "Arrival time must be after departure time."
//                );
//
//                return;
//            }
//
//
//            // =================================================
//            // CREATE FLIGHT BOOKING
//            // =================================================
//
//            FlightBooking flightBooking =
//                    new FlightBooking(
//                            bookingId,
//                            requestId,
//                            vendorId,
//                            LocalDateTime.now(),
//                            bookingCost,
//                            BookingStatus.PENDING,
//                            airline,
//                            flightNumber,
//                            source,
//                            destination,
//                            departureTime,
//                            arrivalTime,
//                            travelClass,
//                            seatNumber
//                    );
//
//
//            bookingService.createBooking(
//                    flightBooking
//            );
//
//
//            System.out.println(
//                    "Flight booked successfully."
//            );
//
//            System.out.println(
//                    "Booking ID : "
//                            + bookingId
//            );
//
//            System.out.println(
//                    flightBooking
//            );
//
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Error: " + e.getMessage()
//            );
//        }
//    }


    // =========================================================
    // BOOK HOTEL
    // =========================================================

//    public void bookHotel() {
//
//        try {
//
//            // =================================================
//            // AUTO-GENERATE BOOKING ID
//            // =================================================
//
//            String bookingId =
//                    IdGenerator.generateBookingId();
//
//            System.out.println(
//                    "Generated Booking ID : "
//                            + bookingId
//            );
//
//
//            String requestId =
//                    InputUtility.readString(
//                            "Enter Travel Request ID: "
//                    ).toUpperCase();
//
//
//            String vendorId =
//                    InputUtility.readString(
//                            "Enter Vendor ID: "
//                    ).toUpperCase();
//
//
//            String hotelName =
//                    InputUtility.readString(
//                            "Enter Hotel Name: "
//                    );
//
//
//            String location =
//                    InputUtility.readString(
//                            "Enter Hotel Location: "
//                    );
//
//
//            LocalDate checkInDate =
//                    InputUtility.readDate(
//                            "Enter Check-in Date"
//                    );
//
//
//            LocalDate checkOutDate =
//                    InputUtility.readDate(
//                            "Enter Check-out Date"
//                    );
//
//
//            String roomType =
//                    InputUtility.readString(
//                            "Enter Room Type: "
//                    );
//
//
//            int numberOfRooms =
//                    InputUtility.readInt(
//                            "Enter Number of Rooms: "
//                    );
//
//
//            double costPerNight =
//                    InputUtility.readDouble(
//                            "Enter Cost Per Night: "
//                    );
//
//
//            // =================================================
//            // VALIDATION
//            // =================================================
//
//            if (!ValidationUtility.isValidId(
//                    requestId)) {
//
//                System.out.println(
//                        "Invalid Travel Request ID."
//                );
//
//                return;
//            }
//
//
//            if (travelRequestService
//                    .searchRequestById(requestId)
//                    .isEmpty()) {
//
//                System.out.println(
//                        "Travel request not found."
//                );
//
//                return;
//            }
//
//
//            if (numberOfRooms <= 0) {
//
//                System.out.println(
//                        "Number of rooms must be greater than zero."
//                );
//
//                return;
//            }
//
//
//            if (!ValidationUtility.isValidAmount(
//                    costPerNight)) {
//
//                System.out.println(
//                        "Cost per night must be greater than zero."
//                );
//
//                return;
//            }
//
//
//            if (checkOutDate.isBefore(
//                    checkInDate)
//                    ||
//                    checkOutDate.isEqual(
//                            checkInDate)) {
//
//                System.out.println(
//                        "Check-out date must be after check-in date."
//                );
//
//                return;
//            }
//
//
//            // =================================================
//            // CREATE HOTEL BOOKING
//            // =================================================
//
//            HotelBooking hotelBooking =
//                    new HotelBooking(
//                            bookingId,
//                            requestId,
//                            vendorId,
//                            LocalDateTime.now(),
//                            0.0,
//                            BookingStatus.PENDING,
//                            hotelName,
//                            location,
//                            checkInDate,
//                            checkOutDate,
//                            roomType,
//                            numberOfRooms,
//                            costPerNight
//                    );
//
//
//            bookingService.createBooking(
//                    hotelBooking
//            );
//
//
//            System.out.println(
//                    "Hotel booked successfully."
//            );
//
//            System.out.println(
//                    "Booking ID : "
//                            + bookingId
//            );
//
//            System.out.println(
//                    "Total Hotel Cost: "
//                            + hotelBooking.getBookingCost()
//            );
//
//            System.out.println(
//                    hotelBooking
//            );
//
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Error: " + e.getMessage()
//            );
//        }
//    }


    // =========================================================
    // BOOK TRANSPORT
    // =========================================================

//    public void bookTransport() {
//
//        try {
//
//            // =================================================
//            // AUTO-GENERATE BOOKING ID
//            // =================================================
//
//            String bookingId =
//                    IdGenerator.generateBookingId();
//
//            System.out.println(
//                    "Generated Booking ID : "
//                            + bookingId
//            );
//
//
//            String requestId =
//                    InputUtility.readString(
//                            "Enter Travel Request ID: "
//                    ).toUpperCase();
//
//
//            String vendorId =
//                    InputUtility.readString(
//                            "Enter Vendor ID: "
//                    ).toUpperCase();
//
//
//            String transportType =
//                    InputUtility.readString(
//                            "Enter Transport Type: "
//                    );
//
//
//            String providerName =
//                    InputUtility.readString(
//                            "Enter Provider Name: "
//                    );
//
//
//            String pickupLocation =
//                    InputUtility.readString(
//                            "Enter Pickup Location: "
//                    );
//
//
//            String dropLocation =
//                    InputUtility.readString(
//                            "Enter Drop Location: "
//                    );
//
//
//            LocalDateTime pickupTime =
//                    InputUtility.readDateTime(
//                            "Enter Pickup Date and Time"
//                    );
//
//
//            String vehicleNumber =
//                    InputUtility.readString(
//                            "Enter Vehicle Number: "
//                    ).toUpperCase();
//
//
//            double distance =
//                    InputUtility.readDouble(
//                            "Enter Distance in KM: "
//                    );
//
//
//            double costPerKm =
//                    InputUtility.readDouble(
//                            "Enter Cost Per KM: "
//                    );
//
//
//            // =================================================
//            // VALIDATION
//            // =================================================
//
//            if (!ValidationUtility.isValidId(
//                    requestId)) {
//
//                System.out.println(
//                        "Invalid Travel Request ID."
//                );
//
//                return;
//            }
//
//
//            if (travelRequestService
//                    .searchRequestById(requestId)
//                    .isEmpty()) {
//
//                System.out.println(
//                        "Travel request not found."
//                );
//
//                return;
//            }
//
//
//            if (!ValidationUtility.isValidAmount(
//                    distance)
//                    ||
//                    !ValidationUtility.isValidAmount(
//                            costPerKm)) {
//
//                System.out.println(
//                        "Distance and cost per KM "
//                                + "must be greater than zero."
//                );
//
//                return;
//            }
//
//
//            // =================================================
//            // CREATE TRANSPORT BOOKING
//            // =================================================
//
//            TransportBooking transportBooking =
//                    new TransportBooking(
//                            bookingId,
//                            requestId,
//                            vendorId,
//                            LocalDateTime.now(),
//                            0.0,
//                            BookingStatus.PENDING,
//                            transportType,
//                            providerName,
//                            pickupLocation,
//                            dropLocation,
//                            pickupTime,
//                            vehicleNumber,
//                            distance,
//                            costPerKm
//                    );
//
//
//            bookingService.createBooking(
//                    transportBooking
//            );
//
//
//            System.out.println(
//                    "Transport booked successfully."
//            );
//
//            System.out.println(
//                    "Booking ID : "
//                            + bookingId
//            );
//
//            System.out.println(
//                    "Total Transport Cost: "
//                            + transportBooking
//                            .getBookingCost()
//            );
//
//            System.out.println(
//                    transportBooking
//            );
//
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Error: " + e.getMessage()
//            );
//        }
//    }


    // =========================================================
    // SEARCH BOOKING
    // =========================================================

//    public void searchBooking() {
//
//        String bookingId =
//                InputUtility.readString(
//                        "Enter Booking ID: "
//                ).toUpperCase();
//
//
//        bookingService
//                .searchBookingById(bookingId)
//                .ifPresentOrElse(
//
//                        System.out::println,
//
//                        () -> System.out.println(
//                                "Booking not found."
//                        )
//                );
//    }


    // =========================================================
    // VIEW ALL BOOKINGS
    // =========================================================

//    public void viewAllBookings() {
//
//        System.out.println(
//                "\n--- ALL BOOKINGS ---"
//        );
//
//        List<Booking> bookings;
//
//        if (SessionManager.isAdmin()) {
//
//            bookings =
//                    bookingService.getAllBookings();
//
//        } else {
//
//            bookings =
//                    bookingService.getMyBookings();
//        }
//
//        if (bookings == null ||
//                bookings.isEmpty()) {
//
//            System.out.println(
//                    "No bookings available."
//            );
//
//            return;
//        }
//
//        int pageSize =
//                InputUtility.readInt(
//                        "Enter page size: "
//                );
//
//        if (pageSize <= 0) {
//
//            System.out.println(
//                    "Page size must be greater than zero."
//            );
//
//            return;
//        }
//
//        int totalPages =
//                PaginationUtility.getTotalPages(
//                        bookings.size(),
//                        pageSize
//                );
//
//        int currentPage = 1;
//
//        while (true) {
//
//            List<Booking> page =
//                    PaginationUtility.getPage(
//                            bookings,
//                            currentPage,
//                            pageSize
//                    );
//
//            List<String[]> rows =
//                    page.stream()
//                            .map(booking ->
//                                    new String[]{
//                                            booking.getBookingId(),
//                                            booking.getRequestId(),
//                                            booking.getBookingType() != null
//                                                    ? booking.getBookingType().name()
//                                                    : "",
//                                            booking.getVendorId(),
//                                            String.valueOf(
//                                                    booking.getBookingDate()),
//                                            String.valueOf(
//                                                    booking.getBookingCost()),
//                                            booking.getBookingStatus() != null
//                                                    ? booking.getBookingStatus().name()
//                                                    : ""
//                                    })
//                            .toList();
//
//            TablePrinter.printTable(
//                    "BOOKINGS",
//                    new String[]{
//                            "BOOKING ID",
//                            "REQUEST ID",
//                            "TYPE",
//                            "VENDOR",
//                            "BOOKING DATE",
//                            "COST",
//                            "STATUS"
//                    },
//                    rows
//            );
//
//            TablePrinter.printPageInfo(
//                    currentPage,
//                    totalPages
//            );
//
//            System.out.println();
//            System.out.println("1. Next Page");
//            System.out.println("2. Previous Page");
//            System.out.println("0. Back");
//
//            int choice =
//                    InputUtility.readInt(
//                            "Enter choice: "
//                    );
//
//            if (choice == 1) {
//
//                if (currentPage < totalPages) {
//
//                    currentPage++;
//
//                } else {
//
//                    System.out.println(
//                            "Already on the last page."
//                    );
//                }
//
//            } else if (choice == 2) {
//
//                if (currentPage > 1) {
//
//                    currentPage--;
//
//                } else {
//
//                    System.out.println(
//                            "Already on the first page."
//                    );
//                }
//
//            } else if (choice == 0) {
//
//                break;
//
//            } else {
//
//                System.out.println(
//                        "Invalid choice."
//                );
//            }
//        }
//    }


    // =========================================================
    // VIEW BOOKINGS BY REQUEST
    // =========================================================

//    public void viewBookingsByRequest() {
//
//        String requestId =
//                InputUtility.readString(
//                        "Enter Travel Request ID: "
//                ).toUpperCase();
//
//        try {
//
//            List<Booking> bookings =
//                    bookingService
//                            .getBookingsByRequestId(
//                                    requestId
//                            );
//
//            if (bookings.isEmpty()) {
//
//                System.out.println(
//                        "No bookings found for request: "
//                                + requestId
//                );
//
//                return;
//            }
//
//            int pageSize =
//                    InputUtility.readInt(
//                            "Enter page size: "
//                    );
//
//            if (pageSize <= 0) {
//
//                System.out.println(
//                        "Page size must be greater than zero."
//                );
//
//                return;
//            }
//
//            int totalPages =
//                    PaginationUtility.getTotalPages(
//                            bookings.size(),
//                            pageSize
//                    );
//
//            int currentPage = 1;
//
//            while (true) {
//
//                List<Booking> page =
//                        PaginationUtility.getPage(
//                                bookings,
//                                currentPage,
//                                pageSize
//                        );
//
//                List<String[]> rows =
//                        page.stream()
//                                .map(booking ->
//                                        new String[]{
//                                                booking.getBookingId(),
//                                                booking.getRequestId(),
//                                                booking.getBookingType() != null
//                                                        ? booking.getBookingType().name()
//                                                        : "",
//                                                booking.getVendorId(),
//                                                String.valueOf(
//                                                        booking.getBookingDate()),
//                                                String.valueOf(
//                                                        booking.getBookingCost()),
//                                                booking.getBookingStatus() != null
//                                                        ? booking.getBookingStatus().name()
//                                                        : ""
//                                        })
//                                .toList();
//
//                TablePrinter.printTable(
//                        "BOOKINGS FOR " + requestId,
//                        new String[]{
//                                "BOOKING ID",
//                                "REQUEST ID",
//                                "TYPE",
//                                "VENDOR",
//                                "BOOKING DATE",
//                                "COST",
//                                "STATUS"
//                        },
//                        rows
//                );
//
//                TablePrinter.printPageInfo(
//                        currentPage,
//                        totalPages
//                );
//
//                System.out.println();
//                System.out.println("1. Next Page");
//                System.out.println("2. Previous Page");
//                System.out.println("0. Back");
//
//                int choice =
//                        InputUtility.readInt(
//                                "Enter choice: "
//                        );
//
//                if (choice == 1) {
//
//                    if (currentPage < totalPages) {
//                        currentPage++;
//                    } else {
//                        System.out.println(
//                                "Already on the last page."
//                        );
//                    }
//
//                } else if (choice == 2) {
//
//                    if (currentPage > 1) {
//                        currentPage--;
//                    } else {
//                        System.out.println(
//                                "Already on the first page."
//                        );
//                    }
//
//                } else if (choice == 0) {
//
//                    break;
//
//                } else {
//
//                    System.out.println(
//                            "Invalid choice."
//                    );
//                }
//            }
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Error: " + e.getMessage()
//            );
//        }
//    }


    // =========================================================
    // CANCEL BOOKING
    // =========================================================

    public void cancelBooking() {

        try {

            String bookingId =
                    InputUtility.readString(
                            "Enter Booking ID: "
                    ).toUpperCase();


            String reason =
                    InputUtility.readString(
                            "Enter Cancellation Reason: "
                    );

//
//            bookingService.cancelBooking(
//                    bookingId,
//                    reason
//            );


            System.out.println(
                    "Booking cancelled successfully."
            );


        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // GENERATE ITINERARY
    // =========================================================

//    public void generateItinerary() {
//
//        try {
//
//            // =================================================
//            // AUTO-GENERATE ITINERARY ID
//            // =================================================
//
//            String itineraryId =
//                    IdGenerator.generateItineraryId();
//
//            System.out.println(
//                    "Generated Itinerary ID : "
//                            + itineraryId
//            );
//
//
//            String requestId =
//                    InputUtility.readString(
//                            "Enter Travel Request ID: "
//                    ).toUpperCase();
//
//
//            // =================================================
//            // CHECK TRAVEL REQUEST
//            // =================================================
//
//            if (travelRequestService
//                    .searchRequestById(requestId)
//                    .isEmpty()) {
//
//                System.out.println(
//                        "Travel request not found."
//                );
//
//                return;
//            }
//
//
//            // =================================================
//            // GET BOOKINGS
//            // =================================================
//
//            var bookings =
//                    bookingService
//                            .getBookingsByRequestId(
//                                    requestId
//                            );
//
//
//            if (bookings.isEmpty()) {
//
//                System.out.println(
//                        "No bookings available for this travel request."
//                );
//
//                return;
//            }
//
//
//            // =================================================
//            // GENERATE ITINERARY
//            // =================================================
//
//            Itinerary itinerary =
//                    itineraryService.generateItinerary(
//                            itineraryId,
//                            requestId,
//                            bookings
//                    );
//
//
//            System.out.println(
//                    "Itinerary generated successfully."
//            );
//
//            System.out.println(
//                    "Itinerary ID : "
//                            + itineraryId
//            );
//
//            System.out.println(
//                    itinerary.generateSummary()
//            );
//
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Error: " + e.getMessage()
//            );
//        }
//    }


    // =========================================================
    // VIEW ITINERARY
    // =========================================================

//    public void viewItinerary() {
//
//        String itineraryId =
//                InputUtility.readString(
//                        "Enter Itinerary ID: "
//                ).toUpperCase();
//
//
//        itineraryService
//                .searchItineraryById(itineraryId)
//                .ifPresentOrElse(
//
//                        itinerary -> {
//
//                            System.out.println(
//                                    "\n--- ITINERARY ---"
//                            );
//
//                            System.out.println(
//                                    itinerary.generateSummary()
//                            );
//
//                            System.out.println(
//                                    "\nBooking Segments:"
//                            );
//
//                            itinerary
//                                    .getSegments()
//                                    .forEach(
//                                            System.out::println
//                                    );
//                        },
//
//                        () -> System.out.println(
//                                "Itinerary not found."
//                        )
//                );
//    }
}