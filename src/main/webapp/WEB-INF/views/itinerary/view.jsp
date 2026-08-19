<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Itinerary Details</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            padding: 30px;
        }

        .container {
            width: 95%;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
        }

        .header {
            margin-bottom: 25px;
        }

        .card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 20px;
            margin-bottom: 20px;
        }

        .flight {
            border-left: 5px solid #0d6efd;
        }

        .hotel {
            border-left: 5px solid #198754;
        }

        .transport {
            border-left: 5px solid #fd7e14;
        }

        .row {
            display: flex;
            flex-wrap: wrap;
            gap: 20px;
        }

        .field {
            min-width: 220px;
        }

        .label {
            font-weight: bold;
            color: #555;
        }

        .button {
            padding: 8px 14px;
            text-decoration: none;
            background: #6c757d;
            color: white;
            border-radius: 4px;
        }

        .empty {
            padding: 20px;
            background: #f8f9fa;
            border: 1px solid #ddd;
        }

    </style>

</head>

<body>

<div class="container">

    <c:choose>

        <c:when test="${empty itinerary}">

            <h2>Itinerary Not Found</h2>

            <p>
                The requested itinerary could not be found
                or you do not have permission to view it.
            </p>

        </c:when>


        <c:otherwise>

            <div class="header">

                <h2>
                    Itinerary Details
                </h2>

                <div class="row">

                    <div class="field">

                        <span class="label">
                            Itinerary ID:
                        </span>

                        ${itinerary.itineraryId}

                    </div>

                    <div class="field">

                        <span class="label">
                            Travel Request ID:
                        </span>

                        ${itinerary.requestId}

                    </div>

                    <div class="field">

                        <span class="label">
                            Generated Date:
                        </span>

                        ${itinerary.generatedDate}

                    </div>

                </div>

            </div>


            <h3>
                Travel Segments
            </h3>


            <c:if test="${empty itinerary.segments}">

                <div class="empty">

                    No booking segments found.

                </div>

            </c:if>


            <c:forEach
                    var="booking"
                    items="${itinerary.segments}">


                <!-- ================================================= -->
                <!-- FLIGHT -->
                <!-- ================================================= -->

                <c:if
                        test="${booking.bookingType.name() == 'FLIGHT'}">

                    <div class="card flight">

                        <h3>
                            Flight Booking
                        </h3>

                        <div class="row">

                            <div class="field">
                                <span class="label">
                                    Booking ID:
                                </span>
                                ${booking.bookingId}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Airline:
                                </span>
                                ${booking.airline}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Flight Number:
                                </span>
                                ${booking.flightNumber}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Source:
                                </span>
                                ${booking.source}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Destination:
                                </span>
                                ${booking.destination}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Departure:
                                </span>
                                ${booking.departureTime}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Arrival:
                                </span>
                                ${booking.arrivalTime}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Class:
                                </span>
                                ${booking.travelClass}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Seat:
                                </span>
                                ${booking.seatNumber}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Cost:
                                </span>
                                ${booking.bookingCost}
                            </div>

                        </div>

                    </div>

                </c:if>


                <!-- ================================================= -->
                <!-- HOTEL -->
                <!-- ================================================= -->

                <c:if
                        test="${booking.bookingType.name() == 'HOTEL'}">

                    <div class="card hotel">

                        <h3>
                            Hotel Booking
                        </h3>

                        <div class="row">

                            <div class="field">
                                <span class="label">
                                    Booking ID:
                                </span>
                                ${booking.bookingId}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Hotel:
                                </span>
                                ${booking.hotelName}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Location:
                                </span>
                                ${booking.location}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Check-in:
                                </span>
                                ${booking.checkInDate}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Check-out:
                                </span>
                                ${booking.checkOutDate}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Room Type:
                                </span>
                                ${booking.roomType}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Rooms:
                                </span>
                                ${booking.numberOfRooms}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Cost / Night:
                                </span>
                                ${booking.costPerNight}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Total Cost:
                                </span>
                                ${booking.bookingCost}
                            </div>

                        </div>

                    </div>

                </c:if>


                <!-- ================================================= -->
                <!-- TRANSPORT -->
                <!-- ================================================= -->

                <c:if
                        test="${booking.bookingType.name() == 'TRANSPORT'}">

                    <div class="card transport">

                        <h3>
                            Transport Booking
                        </h3>

                        <div class="row">

                            <div class="field">
                                <span class="label">
                                    Booking ID:
                                </span>
                                ${booking.bookingId}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Transport Type:
                                </span>
                                ${booking.transportType}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Provider:
                                </span>
                                ${booking.providerName}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Pickup:
                                </span>
                                ${booking.pickupLocation}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Drop:
                                </span>
                                ${booking.dropLocation}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Pickup Time:
                                </span>
                                ${booking.pickupTime}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Vehicle:
                                </span>
                                ${booking.vehicleNumber}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Distance:
                                </span>
                                ${booking.distance}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Cost / KM:
                                </span>
                                ${booking.costPerKm}
                            </div>

                            <div class="field">
                                <span class="label">
                                    Total Cost:
                                </span>
                                ${booking.bookingCost}
                            </div>

                        </div>

                    </div>

                </c:if>


            </c:forEach>


            <br>

            <a
                    class="button"
                    href="${pageContext.request.contextPath}/itinerary/list">

                Back to Itineraries

            </a>

        </c:otherwise>

    </c:choose>

</div>

</body>

</html>