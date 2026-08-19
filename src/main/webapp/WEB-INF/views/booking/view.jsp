<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Booking Details</title>

    <style>

        body {
            font-family: Arial;
            background: #f4f6f8;
            padding: 40px;
        }

        .container {
            width: 700px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th,
        td {
            border: 1px solid #ddd;
            padding: 10px;
        }

        th {
            width: 35%;
        }

        .pay {
            background: #198754;
            color: white;
            padding: 10px 18px;
            text-decoration: none;
            display: inline-block;
        }

        .cancel {
            background: #dc3545;
            color: white;
            padding: 10px;
            border: none;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Booking Details</h2>


    <c:if test="${empty booking}">

        <p>
            Booking not found.
        </p>

    </c:if>


    <c:if test="${not empty booking}">

        <table>

            <tr>
                <th>Booking ID</th>
                <td>${booking.bookingId}</td>
            </tr>

            <tr>
                <th>Travel Request</th>
                <td>${booking.requestId}</td>
            </tr>

            <tr>
                <th>Booking Type</th>
                <td>${booking.bookingType}</td>
            </tr>

            <tr>
                <th>Vendor</th>
                <td>${booking.vendorId}</td>
            </tr>

            <tr>
                <th>Booking Date</th>
                <td>${booking.bookingDate}</td>
            </tr>

            <tr>
                <th>Cost</th>
                <td>${booking.bookingCost}</td>
            </tr>

            <tr>
                <th>Status</th>
                <td>${booking.bookingStatus}</td>
            </tr>

        </table>


        <br>


        <!-- =============================== -->
        <!-- PAYMENT -->
        <!-- =============================== -->

        <c:if
                test="${booking.bookingStatus == 'PENDING'}">

            <h3>
                Payment Required
            </h3>

            <p>
                This booking is waiting for payment.
            </p>

            <a
                    class="pay"
                    href="${pageContext.request.contextPath}/payment/pay/${booking.bookingId}">

                Proceed to Payment

            </a>

        </c:if>


        <c:if
                test="${booking.bookingStatus == 'BOOKED'}">

            <h3>
                Payment Completed
            </h3>

            <p>
                Booking is confirmed.
            </p>

        </c:if>


        <br><br>


        <!-- =============================== -->
        <!-- CANCEL -->
        <!-- =============================== -->

        <c:if
                test="${booking.bookingStatus != 'CANCELLED'
                       && booking.bookingStatus != 'COMPLETED'}">

            <form
                    action="${pageContext.request.contextPath}/booking/cancel/${booking.bookingId}"
                    method="post">

                <input
                        type="text"
                        name="reason"
                        placeholder="Cancellation reason"
                        required/>

                <button
                        class="cancel"
                        type="submit">

                    Cancel Booking

                </button>

            </form>

        </c:if>

    </c:if>


    <br><br>

    <a href="${pageContext.request.contextPath}/booking/list">
        Back to Bookings
    </a>

</div>

</body>

</html>