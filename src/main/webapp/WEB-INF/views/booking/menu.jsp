<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>

<head>

    <title>Booking & Itinerary Management</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            margin: 0;
            padding: 35px;
        }

        .container {
            width: 90%;
            max-width: 1000px;
            margin: auto;
            background: white;
            padding: 35px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
        }

        h2 {
            margin-bottom: 8px;
        }

        .subtitle {
            color: #666;
            margin-bottom: 30px;
        }

        .section {
            margin-top: 30px;
        }

        .section h3 {
            border-bottom: 1px solid #ddd;
            padding-bottom: 8px;
        }

        .menu-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 12px;
        }

        .menu-item {
            padding: 15px;
            border: 1px solid #ddd;
            border-radius: 8px;
            background: #f8f9fa;
        }

        .menu-item:hover {
            background: #eef1f4;
        }

        .menu-item a {
            text-decoration: none;
            color: #212529;
            font-size: 16px;
            font-weight: 500;
        }

        .input-box {
            margin-top: 8px;
        }

        .input-box input {
            padding: 8px;
            width: 180px;
        }

        .input-box button {
            padding: 8px 14px;
            cursor: pointer;
        }

        .back {
            margin-top: 35px;
        }

        .back a {
            text-decoration: none;
        }

    </style>

</head>


<body>


<div class="container">

    <h2>
        Booking & Itinerary Management
    </h2>

    <p class="subtitle">
        Manage flight, hotel, transport bookings,
        payments and travel-related booking activities.
    </p>


    <!-- ===================================================== -->
    <!-- BOOKING CREATION -->
    <!-- ===================================================== -->

    <div class="section">

        <h3>
            Booking
        </h3>


        <div class="menu-grid">


            <!-- FLIGHT -->

            <div class="menu-item">

                <a href="#">
                    1. Book Flight
                </a>

                <div class="input-box">

                    <form
                            action="${pageContext.request.contextPath}/booking/flight/add"
                            method="get">

                        <input
                                type="text"
                                name="requestId"
                                placeholder="Travel Request ID"
                                required/>

                        <button type="submit">
                            Continue
                        </button>

                    </form>

                </div>

            </div>


            <!-- HOTEL -->

            <div class="menu-item">

                <a href="#">
                    2. Book Hotel
                </a>

                <div class="input-box">

                    <form
                            action="${pageContext.request.contextPath}/booking/hotel/add"
                            method="get">

                        <input
                                type="text"
                                name="requestId"
                                placeholder="Travel Request ID"
                                required/>

                        <button type="submit">
                            Continue
                        </button>

                    </form>

                </div>

            </div>


            <!-- TRANSPORT -->

            <div class="menu-item">

                <a href="#">
                    3. Book Transport
                </a>

                <div class="input-box">

                    <form
                            action="${pageContext.request.contextPath}/booking/transport/add"
                            method="get">

                        <input
                                type="text"
                                name="requestId"
                                placeholder="Travel Request ID"
                                required/>

                        <button type="submit">
                            Continue
                        </button>

                    </form>

                </div>

            </div>


            <!-- ALL BOOKINGS -->

            <div class="menu-item">

                <a href="${pageContext.request.contextPath}/booking/list">

                    4. View All Bookings

                </a>

            </div>


            <!-- MY BOOKINGS -->

            <div class="menu-item">

                <a href="${pageContext.request.contextPath}/booking/my">

                    5. View My Bookings

                </a>

            </div>


            <!-- BY REQUEST -->

            <div class="menu-item">

                <a href="#">

                    6. View Bookings By Travel Request

                </a>

                <div class="input-box">

                    <form
                            action="${pageContext.request.contextPath}/booking/request/REQUEST_ID"
                            method="get"
                            onsubmit="this.action =
                            this.action.replace(
                            'REQUEST_ID',
                            this.requestId.value
                            );">

                        <input
                                type="text"
                                name="requestId"
                                placeholder="Travel Request ID"
                                required/>

                        <button type="submit">
                            View
                        </button>

                    </form>

                </div>

            </div>


            <!-- SEARCH BOOKING -->

            <div class="menu-item">

                <a href="#">

                    7. View Booking

                </a>

                <div class="input-box">

                    <form
                            action="${pageContext.request.contextPath}/booking/view/BOOKING_ID"
                            method="get"
                            onsubmit="this.action =
                            this.action.replace(
                            'BOOKING_ID',
                            this.bookingId.value
                            );">

                        <input
                                type="text"
                                name="bookingId"
                                placeholder="Booking ID"
                                required/>

                        <button type="submit">
                            Search
                        </button>

                    </form>

                </div>

            </div>


            <!-- PAYMENT HISTORY -->

            <div class="menu-item">

                <a href="${pageContext.request.contextPath}/payment/history">

                    8. Payment History

                </a>

            </div>


        </div>

    </div>


    <!-- ===================================================== -->
    <!-- PAYMENT -->
    <!-- ===================================================== -->

    <div class="section">

        <h3>
            Payment
        </h3>


        <div class="menu-grid">


            <div class="menu-item">

                <a href="#">

                    9. Make Booking Payment

                </a>

                <div class="input-box">

                    <form
                            action="${pageContext.request.contextPath}/payment/pay/BOOKING_ID"
                            method="get"
                            onsubmit="this.action =
                            this.action.replace(
                            'BOOKING_ID',
                            this.bookingId.value
                            );">

                        <input
                                type="text"
                                name="bookingId"
                                placeholder="Booking ID"
                                required/>

                        <button type="submit">
                            Proceed to Payment
                        </button>

                    </form>

                </div>

            </div>


        </div>

    </div>


    <!-- ===================================================== -->
    <!-- BOOKING ACTIONS -->
    <!-- ===================================================== -->

    <div class="section">

        <h3>
            Booking Actions
        </h3>

        <p>
            <strong>Confirm Booking:</strong>
            Booking is confirmed automatically through the
            successful payment flow.
        </p>

        <p>
            <strong>Cancel Booking:</strong>
            Use the <b>View</b> option from the booking list
            and cancel the selected booking with a reason.
        </p>

    </div>


    <!-- ===================================================== -->
    <!-- ITINERARY -->
    <!-- ===================================================== -->

    <div class="section">

        <h3>
            Itinerary
        </h3>

        <p>
            Itinerary management will be available here
            after the ItineraryController and service are implemented.
        </p>

    </div>


    <!-- ===================================================== -->
    <!-- BACK -->
    <!-- ===================================================== -->

    <div class="back">

        <a href="${pageContext.request.contextPath}/home">

            ← Back to Home

        </a>

    </div>


</div>


</body>

</html>