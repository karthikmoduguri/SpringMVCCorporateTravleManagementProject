package com.crimsonlogic.corporatetravelmanagement.utility.booking;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.FlightBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.HotelBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.TransportBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Itinerary;
import com.crimsonlogic.corporatetravelmanagement.service.booking.BookingService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.ItineraryService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.TravelRequestService;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookingUtility {

    private final BookingService bookingService;
    private final TravelRequestService travelRequestService;
    private final ItineraryService itineraryService;


    public BookingUtility(BookingService bookingService,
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

            choice = InputUtility.readInt(
                    "Enter choice: "
            );

            switch (choice) {

                case 1 -> bookFlight();

                case 2 -> bookHotel();

                case 3 -> bookTransport();

                case 4 -> searchBooking();

                case 5 -> viewAllBookings();

                case 6 -> viewBookingsByRequest();

                case 7 -> cancelBooking();

                case 8 -> generateItinerary();

                case 9 -> viewItinerary();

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

    public void bookFlight() {

        try {

            String bookingId =
                    InputUtility.readString(
                            "Enter Booking ID (Example: BK001): "
                    ).toUpperCase();

            String requestId =
                    InputUtility.readString(
                            "Enter Travel Request ID (Example: TR001): "
                    ).toUpperCase();

            String vendorId =
                    InputUtility.readString(
                            "Enter Vendor ID (Example: VEN001): "
                    ).toUpperCase();

            String airline =
                    InputUtility.readString(
                            "Enter Airline (Example: Indigo): "
                    );

            String flightNumber =
                    InputUtility.readString(
                            "Enter Flight Number (Example: 6E501): "
                    ).toUpperCase();

            String source =
                    InputUtility.readString(
                            "Enter Source (Example: Hyderabad): "
                    );

            String destination =
                    InputUtility.readString(
                            "Enter Destination (Example: Bengaluru): "
                    );

            LocalDateTime departureTime =
                    InputUtility.readDateTime(
                            "Enter Departure Date and Time"
                    );

            LocalDateTime arrivalTime =
                    InputUtility.readDateTime(
                            "Enter Arrival Date and Time"
                    );

            String travelClass =
                    InputUtility.readString(
                            "Enter Travel Class (Example: Economy): "
                    );

            String seatNumber =
                    InputUtility.readString(
                            "Enter Seat Number (Example: 12A): "
                    ).toUpperCase();

            double bookingCost =
                    InputUtility.readDouble(
                            "Enter Flight Cost: "
                    );


            if (!ValidationUtility.isValidId(bookingId)) {

                System.out.println(
                        "Invalid Booking ID. Example: BK001"
                );

                return;
            }


            if (travelRequestService
                    .searchRequestById(requestId)
                    .isEmpty()) {

                System.out.println(
                        "Travel request not found."
                );

                return;
            }


            if (!ValidationUtility.isValidAmount(bookingCost)) {

                System.out.println(
                        "Flight cost must be greater than zero."
                );

                return;
            }


            if (arrivalTime.isBefore(departureTime)
                    || arrivalTime.isEqual(departureTime)) {

                System.out.println(
                        "Arrival time must be after departure time."
                );

                return;
            }


            FlightBooking flightBooking =
                    new FlightBooking(
                            bookingId,
                            requestId,
                            vendorId,
                            LocalDateTime.now(),
                            bookingCost,
                            "PENDING",
                            airline,
                            flightNumber,
                            source,
                            destination,
                            departureTime,
                            arrivalTime,
                            travelClass,
                            seatNumber
                    );


            bookingService.createBooking(
                    flightBooking,
                    travelRequestService
            );


            System.out.println(
                    "Flight booked successfully."
            );

            System.out.println(flightBooking);

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // BOOK HOTEL
    // =========================================================

    public void bookHotel() {

        try {

            String bookingId =
                    InputUtility.readString(
                            "Enter Booking ID (Example: BK002): "
                    ).toUpperCase();

            String requestId =
                    InputUtility.readString(
                            "Enter Travel Request ID (Example: TR001): "
                    ).toUpperCase();

            String vendorId =
                    InputUtility.readString(
                            "Enter Vendor ID (Example: VEN002): "
                    ).toUpperCase();

            String hotelName =
                    InputUtility.readString(
                            "Enter Hotel Name (Example: Taj Hotel): "
                    );

            String location =
                    InputUtility.readString(
                            "Enter Hotel Location (Example: Bengaluru): "
                    );

            LocalDate checkInDate =
                    InputUtility.readDate(
                            "Enter Check-in Date"
                    );

            LocalDate checkOutDate =
                    InputUtility.readDate(
                            "Enter Check-out Date"
                    );

            String roomType =
                    InputUtility.readString(
                            "Enter Room Type (Example: Deluxe): "
                    );

            int numberOfRooms =
                    InputUtility.readInt(
                            "Enter Number of Rooms: "
                    );

            double costPerNight =
                    InputUtility.readDouble(
                            "Enter Cost Per Night: "
                    );


            if (!ValidationUtility.isValidId(bookingId)) {

                System.out.println(
                        "Invalid Booking ID. Example: BK002"
                );

                return;
            }


            if (travelRequestService
                    .searchRequestById(requestId)
                    .isEmpty()) {

                System.out.println(
                        "Travel request not found."
                );

                return;
            }


            if (numberOfRooms <= 0) {

                System.out.println(
                        "Number of rooms must be greater than zero."
                );

                return;
            }


            if (!ValidationUtility.isValidAmount(costPerNight)) {

                System.out.println(
                        "Cost per night must be greater than zero."
                );

                return;
            }


            if (checkOutDate.isBefore(checkInDate)
                    || checkOutDate.isEqual(checkInDate)) {

                System.out.println(
                        "Check-out date must be after check-in date."
                );

                return;
            }


            HotelBooking hotelBooking =
                    new HotelBooking(
                            bookingId,
                            requestId,
                            vendorId,
                            LocalDateTime.now(),
                            0.0,
                            "PENDING",
                            hotelName,
                            location,
                            checkInDate,
                            checkOutDate,
                            roomType,
                            numberOfRooms,
                            costPerNight
                    );


            bookingService.createBooking(
                    hotelBooking,
                    travelRequestService
            );


            System.out.println(
                    "Hotel booked successfully."
            );

            System.out.println(
                    "Total Hotel Cost: "
                            + hotelBooking.getBookingCost()
            );

            System.out.println(hotelBooking);

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // BOOK TRANSPORT
    // =========================================================

    public void bookTransport() {

        try {

            String bookingId =
                    InputUtility.readString(
                            "Enter Booking ID (Example: BK003): "
                    ).toUpperCase();

            String requestId =
                    InputUtility.readString(
                            "Enter Travel Request ID (Example: TR001): "
                    ).toUpperCase();

            String vendorId =
                    InputUtility.readString(
                            "Enter Vendor ID (Example: VEN003): "
                    ).toUpperCase();

            String transportType =
                    InputUtility.readString(
                            "Enter Transport Type (Example: Cab): "
                    );

            String providerName =
                    InputUtility.readString(
                            "Enter Provider Name (Example: Ola): "
                    );

            String pickupLocation =
                    InputUtility.readString(
                            "Enter Pickup Location: "
                    );

            String dropLocation =
                    InputUtility.readString(
                            "Enter Drop Location: "
                    );

            LocalDateTime pickupTime =
                    InputUtility.readDateTime(
                            "Enter Pickup Date and Time"
                    );

            String vehicleNumber =
                    InputUtility.readString(
                            "Enter Vehicle Number: "
                    ).toUpperCase();

            double distance =
                    InputUtility.readDouble(
                            "Enter Distance in KM: "
                    );

            double costPerKm =
                    InputUtility.readDouble(
                            "Enter Cost Per KM: "
                    );


            if (!ValidationUtility.isValidId(bookingId)) {

                System.out.println(
                        "Invalid Booking ID. Example: BK003"
                );

                return;
            }


            if (travelRequestService
                    .searchRequestById(requestId)
                    .isEmpty()) {

                System.out.println(
                        "Travel request not found."
                );

                return;
            }


            if (!ValidationUtility.isValidAmount(distance)
                    || !ValidationUtility.isValidAmount(costPerKm)) {

                System.out.println(
                        "Distance and cost per KM must be greater than zero."
                );

                return;
            }


            TransportBooking transportBooking =
                    new TransportBooking(
                            bookingId,
                            requestId,
                            vendorId,
                            LocalDateTime.now(),
                            0.0,
                            "PENDING",
                            transportType,
                            providerName,
                            pickupLocation,
                            dropLocation,
                            pickupTime,
                            vehicleNumber,
                            distance,
                            costPerKm
                    );


            bookingService.createBooking(
                    transportBooking,
                    travelRequestService
            );


            System.out.println(
                    "Transport booked successfully."
            );

            System.out.println(
                    "Total Transport Cost: "
                            + transportBooking.getBookingCost()
            );

            System.out.println(transportBooking);

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // SEARCH BOOKING
    // =========================================================

    public void searchBooking() {

        String bookingId =
                InputUtility.readString(
                        "Enter Booking ID (Example: BK001): "
                ).toUpperCase();


        bookingService
                .searchBookingById(bookingId)
                .ifPresentOrElse(

                        System.out::println,

                        () -> System.out.println(
                                "Booking not found."
                        )
                );
    }


    // =========================================================
    // VIEW ALL BOOKINGS
    // =========================================================

    public void viewAllBookings() {

        System.out.println(
                "\n--- ALL BOOKINGS ---"
        );


        if (bookingService.getAllBookings().isEmpty()) {

            System.out.println(
                    "No bookings available."
            );

            return;
        }


        bookingService
                .getAllBookings()
                .forEach(System.out::println);
    }


    // =========================================================
    // VIEW BOOKINGS BY REQUEST
    // =========================================================

    public void viewBookingsByRequest() {

        String requestId =
                InputUtility.readString(
                        "Enter Travel Request ID (Example: TR001): "
                ).toUpperCase();


        var bookings =
                bookingService
                        .getBookingsByRequestId(requestId);


        if (bookings.isEmpty()) {

            System.out.println(
                    "No bookings found for request: "
                            + requestId
            );

            return;
        }


        System.out.println(
                "\n--- BOOKINGS FOR " + requestId + " ---"
        );


        bookings.forEach(System.out::println);
    }


    // =========================================================
    // CANCEL BOOKING
    // =========================================================

    public void cancelBooking() {

        try {

            String bookingId =
                    InputUtility.readString(
                            "Enter Booking ID (Example: BK001): "
                    ).toUpperCase();

            String reason =
                    InputUtility.readString(
                            "Enter Cancellation Reason: "
                    );


            bookingService.cancelBooking(
                    bookingId,
                    reason
            );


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

    public void generateItinerary() {

        try {

            String itineraryId =
                    InputUtility.readString(
                            "Enter Itinerary ID (Example: IT001): "
                    ).toUpperCase();

            String requestId =
                    InputUtility.readString(
                            "Enter Travel Request ID (Example: TR001): "
                    ).toUpperCase();


            if (travelRequestService
                    .searchRequestById(requestId)
                    .isEmpty()) {

                System.out.println(
                        "Travel request not found."
                );

                return;
            }


            var bookings =
                    bookingService
                            .getBookingsByRequestId(
                                    requestId
                            );


            if (bookings.isEmpty()) {

                System.out.println(
                        "No bookings available for this travel request."
                );

                return;
            }


            Itinerary itinerary =
                    itineraryService.generateItinerary(
                            itineraryId,
                            requestId,
                            bookings
                    );


            System.out.println(
                    "Itinerary generated successfully."
            );

            System.out.println(
                    itinerary.generateSummary()
            );

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // VIEW ITINERARY
    // =========================================================

    public void viewItinerary() {

        String itineraryId =
                InputUtility.readString(
                        "Enter Itinerary ID (Example: IT001): "
                ).toUpperCase();


        itineraryService
                .searchItineraryById(itineraryId)
                .ifPresentOrElse(

                        itinerary -> {

                            System.out.println(
                                    "\n--- ITINERARY ---"
                            );

                            System.out.println(
                                    itinerary.generateSummary()
                            );

                            System.out.println(
                                    "\nBooking Segments:"
                            );

                            itinerary
                                    .getSegments()
                                    .forEach(System.out::println);
                        },

                        () -> System.out.println(
                                "Itinerary not found."
                        )
                );
    }
}