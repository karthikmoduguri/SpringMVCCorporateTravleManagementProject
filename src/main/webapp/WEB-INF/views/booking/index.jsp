<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Booking Management</title>

    <style>

        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            color: #222;
        }

        .container {
            width: 90%;
            max-width: 1100px;
            margin: 50px auto;
        }

        .header {
            background: #ffffff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
            margin-bottom: 25px;
        }

        .header h1 {
            margin: 0 0 10px;
            font-size: 30px;
        }

        .header p {
            margin: 0;
            color: #666;
        }

        .request-box {
            background: #ffffff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
            margin-bottom: 25px;
        }

        .request-box h2 {
            margin-top: 0;
        }

        .form-group {
            margin-top: 20px;
        }

        label {
            display: block;
            font-weight: bold;
            margin-bottom: 8px;
        }

        select {
            width: 100%;
            padding: 13px;
            border: 1px solid #ccc;
            border-radius: 7px;
            font-size: 15px;
        }

        .booking-grid {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
            margin-top: 25px;
        }

        .booking-card {
            background: #ffffff;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
        }

        .booking-card h3 {
            margin-top: 0;
        }

        .booking-card p {
            color: #666;
            min-height: 45px;
        }

        button {
            width: 100%;
            padding: 13px;
            border: none;
            border-radius: 7px;
            cursor: pointer;
            font-size: 15px;
            font-weight: bold;
        }

        button:disabled {
            background: #aaa;
            cursor: not-allowed;
        }

        .flight {
            background: #2563eb;
            color: white;
        }

        .hotel {
            background: #16a34a;
            color: white;
        }

        .transport {
            background: #ea580c;
            color: white;
        }

        .links {
            margin-top: 25px;
        }

        .links a {
            margin-right: 20px;
            text-decoration: none;
            color: #2563eb;
            font-weight: bold;
        }

        .empty {
            padding: 20px;
            background: #fff3cd;
            border-radius: 8px;
            color: #664d03;
        }

    </style>

</head>

<body>

<div class="container">

    <div class="header">

        <h1>Booking Management</h1>

        <p>
            Select an approved travel request and choose the type
            of booking you want to create.
        </p>

    </div>


    <div class="request-box">

        <h2>Select Travel Request</h2>

        <div class="form-group">

            <label for="requestId">
                Approved Travel Request
            </label>

            <select id="requestId">

                <option value="">
                    -- Select Approved Travel Request --
                </option>

                <c:forEach
                        var="request"
                        items="${travelRequests}">

                    <option value="${request.requestId}">

                        ${request.requestId}
                        -
                        ${request.source}
                        to
                        ${request.destination}

                    </option>

                </c:forEach>

            </select>

        </div>

    </div>


    <div class="booking-grid">

        <!-- ================================================= -->
        <!-- FLIGHT -->
        <!-- ================================================= -->

        <div class="booking-card">

            <h3>✈ Flight Booking</h3>

            <p>
                Create a flight booking for the selected
                approved travel request.
            </p>

            <button
                    id="flightButton"
                    class="flight"
                    disabled
                    onclick="openBooking('flight')">

                Book Flight

            </button>

        </div>


        <!-- ================================================= -->
        <!-- HOTEL -->
        <!-- ================================================= -->

        <div class="booking-card">

            <h3>🏨 Hotel Booking</h3>

            <p>
                Create hotel accommodation for the selected
                approved travel request.
            </p>

            <button
                    id="hotelButton"
                    class="hotel"
                    disabled
                    onclick="openBooking('hotel')">

                Book Hotel

            </button>

        </div>


        <!-- ================================================= -->
        <!-- TRANSPORT -->
        <!-- ================================================= -->

        <div class="booking-card">

            <h3>🚗 Transport Booking</h3>

            <p>
                Create transport booking for the selected
                approved travel request.
            </p>

            <button
                    id="transportButton"
                    class="transport"
                    disabled
                    onclick="openBooking('transport')">

                Book Transport

            </button>

        </div>

    </div>


    <div class="links">

        <a href="${pageContext.request.contextPath}/booking/list">
            View All Bookings
        </a>

        <a href="${pageContext.request.contextPath}/booking/my">
            My Bookings
        </a>

    </div>

</div>


<script>

    const requestSelect =
        document.getElementById("requestId");

    const flightButton =
        document.getElementById("flightButton");

    const hotelButton =
        document.getElementById("hotelButton");

    const transportButton =
        document.getElementById("transportButton");


    requestSelect.addEventListener(
        "change",
        function () {

            const selectedRequest =
                this.value;

            const enabled =
                selectedRequest !== "";

            flightButton.disabled =
                !enabled;

            hotelButton.disabled =
                !enabled;

            transportButton.disabled =
                !enabled;
        }
    );


    function openBooking(type) {

        const requestId =
            requestSelect.value;

        if (!requestId) {

            alert(
                "Please select an approved travel request."
            );

            return;
        }


        const contextPath =
            "${pageContext.request.contextPath}";


        window.location.href =
            contextPath
            + "/booking/"
            + type
            + "/add?requestId="
            + encodeURIComponent(requestId);
    }

</script>

</body>
</html>