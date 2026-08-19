<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="form"
           uri="http://www.springframework.org/tags/form" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>


<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Book Flight</title>


    <style>

        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f4f6f9;
        }

        .container {
            width: 90%;
            max-width: 850px;
            margin: 40px auto;
        }

        .card {
            background: white;
            padding: 35px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
        }

        h1 {
            margin-top: 0;
        }

        .subtitle {
            color: #666;
            margin-bottom: 30px;
        }

        .row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }

        .form-group {
            margin-bottom: 20px;
        }

        label {
            display: block;
            margin-bottom: 7px;
            font-weight: bold;
        }

        input,
        select {
            width: 100%;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 7px;
            font-size: 14px;
        }

        input[readonly] {
            background: #eeeeee;
        }

        .auto {
            color: #2563eb;
            font-size: 12px;
            margin-top: 5px;
        }

        .actions {
            display: flex;
            gap: 15px;
            margin-top: 25px;
        }

        button,
        .back {
            padding: 13px 25px;
            border: none;
            border-radius: 7px;
            cursor: pointer;
            text-decoration: none;
            font-weight: bold;
        }

        button {
            background: #2563eb;
            color: white;
        }

        .back {
            background: #ddd;
            color: #222;
        }

    </style>

</head>


<body>


<div class="container">

    <div class="card">

        <h1>✈ Book Flight</h1>

        <p class="subtitle">
            Create a flight booking for an approved travel request.
        </p>


        <form:form
                method="post"
                modelAttribute="booking"
                action="${pageContext.request.contextPath}/booking/flight/add">


            <!-- ================================================= -->
            <!-- TRAVEL REQUEST -->
            <!-- ================================================= -->

            <div class="form-group">

                <label>
                    Approved Travel Request
                </label>

                <select
                        name="requestId"
                        required>

                    <option value="">
                        -- Select Travel Request --
                    </option>

                    <c:forEach
                            var="request"
                            items="${travelRequests}">

                        <option
                                value="${request.requestId}"
                                ${request.requestId == booking.requestId ? 'selected' : ''}>

                            ${request.requestId}
                            -
                            ${request.source}
                            →
                            ${request.destination}

                        </option>

                    </c:forEach>

                </select>

            </div>


            <div class="row">


                <!-- ================================================= -->
                <!-- VENDOR -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Vendor ID
                    </label>

                    <input
                            type="text"
                            name="vendorId"
                            placeholder="Example: VEN001"
                            required>

                </div>


                <!-- ================================================= -->
                <!-- AIRLINE -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Airline
                    </label>

                    <input
                            type="text"
                            name="airline"
                            placeholder="Example: Indigo"
                            required>

                </div>


            </div>


            <!-- ================================================= -->
            <!-- FLIGHT NUMBER -->
            <!-- ================================================= -->

            <div class="form-group">

                <label>
                    Flight Number
                </label>

                <input
                        type="text"
                        value="Auto Generated"
                        readonly>

                <div class="auto">
                    Flight number will be generated automatically.
                </div>

            </div>


            <div class="row">


                <!-- ================================================= -->
                <!-- SOURCE -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Source
                    </label>

                    <input
                            type="text"
                            name="source"
                            placeholder="Example: Hyderabad"
                            required>

                </div>


                <!-- ================================================= -->
                <!-- DESTINATION -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Destination
                    </label>

                    <input
                            type="text"
                            name="destination"
                            placeholder="Example: Bengaluru"
                            required>

                </div>


            </div>


            <div class="row">


                <!-- ================================================= -->
                <!-- DEPARTURE -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Departure Date & Time
                    </label>

                    <input
                            type="datetime-local"
                            name="departureTime"
                            required>

                </div>


                <!-- ================================================= -->
                <!-- ARRIVAL -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Arrival Date & Time
                    </label>

                    <input
                            type="datetime-local"
                            name="arrivalTime"
                            required>

                </div>


            </div>


            <div class="row">


                <!-- ================================================= -->
                <!-- TRAVEL CLASS -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Travel Class
                    </label>

                    <select
                            name="travelClass"
                            required>

                        <option value="">
                            -- Select Class --
                        </option>

                        <option value="Economy">
                            Economy
                        </option>

                        <option value="Premium Economy">
                            Premium Economy
                        </option>

                        <option value="Business">
                            Business
                        </option>

                        <option value="First">
                            First Class
                        </option>

                    </select>

                </div>


                <!-- ================================================= -->
                <!-- SEAT -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Seat Number
                    </label>

                    <input
                            type="text"
                            name="seatNumber"
                            placeholder="Example: 12A"
                            required>

                </div>


            </div>


            <!-- ================================================= -->
            <!-- COST -->
            <!-- ================================================= -->

            <div class="form-group">

                <label>
                    Flight Cost
                </label>

                <input
                        type="number"
                        step="0.01"
                        min="1"
                        name="bookingCost"
                        placeholder="Enter flight cost"
                        required>

            </div>


            <!-- ================================================= -->
            <!-- ACTIONS -->
            <!-- ================================================= -->

            <div class="actions">

                <button type="submit">
                    Create Flight Booking
                </button>

                <a
                        class="back"
                        href="${pageContext.request.contextPath}/booking">

                    Back

                </a>

            </div>


        </form:form>

    </div>

</div>


</body>

</html>