<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Bookings</title>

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

        h2 {
            margin-bottom: 20px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th,
        td {
            border: 1px solid #ddd;
            padding: 9px;
            text-align: center;
        }

        th {
            background: #f1f3f5;
        }

        .button {
            padding: 6px 10px;
            text-decoration: none;
            margin: 2px;
            display: inline-block;
            border-radius: 4px;
        }

        .pay {
            background: #198754;
            color: white;
        }

        .cancel {
            background: #dc3545;
            color: white;
            border: none;
            padding: 6px 10px;
            border-radius: 4px;
            cursor: pointer;
        }

        .confirmed {
            color: #198754;
            font-weight: bold;
        }

        .pending {
            color: #fd7e14;
            font-weight: bold;
        }

        .cancelled {
            color: #dc3545;
            font-weight: bold;
        }

    </style>

</head>


<body>

<div class="container">

    <h2>Booking Management</h2>


    <!-- ================================================= -->
    <!-- CREATE BOOKING -->
    <!-- ================================================= -->

    <p>
        <strong>To create a booking, select an approved travel request first.</strong>
    </p>


    <c:if test="${not empty requestId}">

        <a
                class="button"
                href="${pageContext.request.contextPath}/booking/flight/add?requestId=${requestId}">

            Book Flight

        </a>


        <a
                class="button"
                href="${pageContext.request.contextPath}/booking/hotel/add?requestId=${requestId}">

            Book Hotel

        </a>


        <a
                class="button"
                href="${pageContext.request.contextPath}/booking/transport/add?requestId=${requestId}">

            Book Transport

        </a>

    </c:if>


    <br><br>


    <!-- ================================================= -->
    <!-- NO BOOKINGS -->
    <!-- ================================================= -->

    <c:if test="${empty bookings}">

        <p>
            No bookings found.
        </p>

    </c:if>


    <!-- ================================================= -->
    <!-- BOOKINGS -->
    <!-- ================================================= -->

    <c:if test="${not empty bookings}">

        <table>

            <thead>

            <tr>

                <th>Booking ID</th>
                <th>Request ID</th>
                <th>Type</th>
                <th>Vendor</th>
                <th>Cost</th>
                <th>Date</th>
                <th>Status</th>
                <th>Actions</th>

            </tr>

            </thead>


            <tbody>

            <c:forEach
                    var="booking"
                    items="${bookings}">

                <tr>

                    <td>
                        ${booking.bookingId}
                    </td>

                    <td>
                        ${booking.requestId}
                    </td>

                    <td>
                        ${booking.bookingType}
                    </td>

                    <td>
                        ${booking.vendorId}
                    </td>

                    <td>
                        ${booking.bookingCost}
                    </td>

                    <td>
                        ${booking.bookingDate}
                    </td>


                    <!-- STATUS -->

                    <td>

                        <c:choose>

                            <c:when
                                    test="${booking.bookingStatus.name() == 'PENDING_PAYMENT'}">

                                <span class="pending">
                                    Pending Payment
                                </span>

                            </c:when>


                            <c:when
                                    test="${booking.bookingStatus.name() == 'BOOKED'}">

                                <span class="confirmed">
                                    Booked
                                </span>

                            </c:when>


                            <c:when
                                    test="${booking.bookingStatus.name() == 'CANCELLED'}">

                                <span class="cancelled">
                                    Cancelled
                                </span>

                            </c:when>


                            <c:when
                                    test="${booking.bookingStatus.name() == 'COMPLETED'}">

                                <span>
                                    Completed
                                </span>

                            </c:when>


                            <c:otherwise>

                                ${booking.bookingStatus}

                            </c:otherwise>

                        </c:choose>

                    </td>


                    <!-- ACTIONS -->

                    <td>

                        <!-- VIEW -->

                        <a
                                class="button"
                                href="${pageContext.request.contextPath}/booking/view/${booking.bookingId}">

                            View

                        </a>


                        <!-- ================================= -->
                        <!-- PAYMENT -->
                        <!-- ================================= -->

                        <c:if
                                test="${booking.bookingStatus.name() == 'PENDING_PAYMENT'}">

                            <a
                                    class="button pay"
                                    href="${pageContext.request.contextPath}/payment/pay/${booking.bookingId}">

                                Pay Now

                            </a>

                        </c:if>


                        <!-- ================================= -->
                        <!-- ALREADY BOOKED -->
                        <!-- ================================= -->

                        <c:if
                                test="${booking.bookingStatus.name() == 'BOOKED'}">

                            <span class="confirmed">

                                Paid / Confirmed

                            </span>

                        </c:if>


                        <!-- ================================= -->
                        <!-- CANCEL -->
                        <!-- ================================= -->

                        <c:if
                                test="${booking.bookingStatus.name() != 'CANCELLED'
                                       && booking.bookingStatus.name() != 'COMPLETED'}">

                            <form
                                    action="${pageContext.request.contextPath}/booking/cancel/${booking.bookingId}"
                                    method="post"
                                    style="display:inline;">

                                <input
                                        type="text"
                                        name="reason"
                                        placeholder="Reason"
                                        required/>

                                <button
                                        class="cancel"
                                        type="submit">

                                    Cancel

                                </button>

                            </form>

                        </c:if>

                    </td>

                </tr>

            </c:forEach>

            </tbody>

        </table>

    </c:if>


    <br>


    <!-- ================================================= -->
    <!-- NAVIGATION -->
    <!-- ================================================= -->

    <a href="${pageContext.request.contextPath}/payment/history">
        Payment History
    </a>

    &nbsp; | &nbsp;

    <a href="${pageContext.request.contextPath}/home">
        Home
    </a>

</div>

</body>

</html>