<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="form"
           uri="http://www.springframework.org/tags/form" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>


<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Book Hotel</title>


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
            background: #16a34a;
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

        <h1>🏨 Book Hotel</h1>

        <p class="subtitle">
            Create hotel accommodation for an approved travel request.
        </p>


        <form:form
                method="post"
                modelAttribute="booking"
                action="${pageContext.request.contextPath}/booking/hotel/add">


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
                            placeholder="Example: VEN002"
                            required>

                </div>


                <!-- ================================================= -->
                <!-- HOTEL NAME -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Hotel Name
                    </label>

                    <input
                            type="text"
                            name="hotelName"
                            placeholder="Example: Taj Bengaluru"
                            required>

                </div>


            </div>


            <!-- ================================================= -->
            <!-- LOCATION -->
            <!-- ================================================= -->

            <div class="form-group">

                <label>
                    Hotel Location
                </label>

                <input
                        type="text"
                        name="location"
                        placeholder="Example: Bengaluru"
                        required>

            </div>


            <div class="row">


                <!-- ================================================= -->
                <!-- CHECK IN -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Check-in Date
                    </label>

                    <input
                            type="date"
                            name="checkInDate"
                            required>

                </div>


                <!-- ================================================= -->
                <!-- CHECK OUT -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Check-out Date
                    </label>

                    <input
                            type="date"
                            name="checkOutDate"
                            required>

                </div>


            </div>


            <div class="row">


                <!-- ================================================= -->
                <!-- ROOM TYPE -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Room Type
                    </label>

                    <select
                            name="roomType"
                            required>

                        <option value="">
                            -- Select Room Type --
                        </option>

                        <option value="Standard">
                            Standard
                        </option>

                        <option value="Deluxe">
                            Deluxe
                        </option>

                        <option value="Executive">
                            Executive
                        </option>

                        <option value="Suite">
                            Suite
                        </option>

                    </select>

                </div>


                <!-- ================================================= -->
                <!-- ROOMS -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Number of Rooms
                    </label>

                    <input
                            type="number"
                            name="numberOfRooms"
                            min="1"
                            value="1"
                            required>

                </div>


            </div>


            <!-- ================================================= -->
            <!-- COST PER NIGHT -->
            <!-- ================================================= -->

            <div class="form-group">

                <label>
                    Cost Per Night
                </label>

                <input
                        type="number"
                        step="0.01"
                        min="1"
                        name="costPerNight"
                        placeholder="Enter cost per night"
                        required>

            </div>


            <!-- ================================================= -->
            <!-- ACTIONS -->
            <!-- ================================================= -->

            <div class="actions">

                <button type="submit">
                    Create Hotel Booking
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