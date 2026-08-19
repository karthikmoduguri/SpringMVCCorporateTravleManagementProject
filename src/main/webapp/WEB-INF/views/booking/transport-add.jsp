<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="form"
           uri="http://www.springframework.org/tags/form" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>


<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Book Transport</title>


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
            background: #ea580c;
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

        <h1>🚗 Book Transport</h1>

        <p class="subtitle">
            Create transport booking for an approved travel request.
        </p>


        <form:form
                method="post"
                modelAttribute="booking"
                action="${pageContext.request.contextPath}/booking/transport/add">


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
                            placeholder="Example: VEN003"
                            required>

                </div>


                <!-- ================================================= -->
                <!-- TRANSPORT TYPE -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Transport Type
                    </label>

                    <select
                            name="transportType"
                            required>

                        <option value="">
                            -- Select Transport --
                        </option>

                        <option value="Cab">
                            Cab
                        </option>

                        <option value="Taxi">
                            Taxi
                        </option>

                        <option value="Bus">
                            Bus
                        </option>

                        <option value="Car Rental">
                            Car Rental
                        </option>

                    </select>

                </div>


            </div>


            <div class="row">


                <!-- ================================================= -->
                <!-- PROVIDER -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Provider Name
                    </label>

                    <input
                            type="text"
                            name="providerName"
                            placeholder="Example: Ola"
                            required>

                </div>


                <!-- ================================================= -->
                <!-- VEHICLE NUMBER -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Vehicle Number
                    </label>

                    <input
                            type="text"
                            name="vehicleNumber"
                            placeholder="Example: KA01AB1234"
                            required>

                </div>


            </div>


            <div class="row">


                <!-- ================================================= -->
                <!-- PICKUP -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Pickup Location
                    </label>

                    <input
                            type="text"
                            name="pickupLocation"
                            placeholder="Example: Hyderabad Airport"
                            required>

                </div>


                <!-- ================================================= -->
                <!-- DROP -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Drop Location
                    </label>

                    <input
                            type="text"
                            name="dropLocation"
                            placeholder="Example: Bengaluru Office"
                            required>

                </div>


            </div>


            <!-- ================================================= -->
            <!-- PICKUP TIME -->
            <!-- ================================================= -->

            <div class="form-group">

                <label>
                    Pickup Date & Time
                </label>

                <input
                        type="datetime-local"
                        name="pickupTime"
                        required>

            </div>


            <div class="row">


                <!-- ================================================= -->
                <!-- DISTANCE -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Distance (KM)
                    </label>

                    <input
                            type="number"
                            step="0.01"
                            min="1"
                            name="distance"
                            placeholder="Example: 35"
                            required>

                </div>


                <!-- ================================================= -->
                <!-- COST PER KM -->
                <!-- ================================================= -->

                <div class="form-group">

                    <label>
                        Cost Per KM
                    </label>

                    <input
                            type="number"
                            step="0.01"
                            min="1"
                            name="costPerKm"
                            placeholder="Example: 25"
                            required>

                </div>


            </div>


            <!-- ================================================= -->
            <!-- ACTIONS -->
            <!-- ================================================= -->

            <div class="actions">

                <button type="submit">
                    Create Transport Booking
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