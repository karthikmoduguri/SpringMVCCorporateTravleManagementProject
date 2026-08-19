<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Payment History</title>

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
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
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
            padding: 10px;
            text-align: center;
        }

        th {
            background: #f1f3f5;
        }

        .success {
            color: green;
            font-weight: bold;
        }

        .failed {
            color: red;
            font-weight: bold;
        }

        .pending {
            color: orange;
            font-weight: bold;
        }

        .back {
            display: inline-block;
            margin-top: 20px;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>
        Payment History
    </h2>


    <c:choose>

        <c:when test="${empty payments}">

            <p>
                No payment records found.
            </p>

        </c:when>


        <c:otherwise>

            <table>

                <thead>

                <tr>

                    <th>Payment ID</th>

                    <th>Booking ID</th>

                    <th>Travel Request</th>

                    <th>Amount</th>

                    <th>Payment Method</th>

                    <th>Purpose</th>

                    <th>Status</th>

                    <th>Transaction ID</th>

                    <th>Payment Date</th>

                    <th>Failure Reason</th>

                </tr>

                </thead>


                <tbody>

                <c:forEach
                        var="payment"
                        items="${payments}">

                    <tr>

                        <td>
                            ${payment.paymentId}
                        </td>

                        <td>
                            ${payment.bookingId}
                        </td>

                        <td>
                            ${payment.travelRequestId}
                        </td>

                        <td>
                            ${payment.amount}
                        </td>

                        <td>
                            ${payment.paymentMethod}
                        </td>

                        <td>
                            ${payment.paymentPurpose}
                        </td>


                        <td>

                            <c:choose>

                                <c:when
                                        test="${payment.status == 'SUCCESS'}">

                                    <span class="success">
                                        SUCCESS
                                    </span>

                                </c:when>


                                <c:when
                                        test="${payment.status == 'FAILED'}">

                                    <span class="failed">
                                        FAILED
                                    </span>

                                </c:when>


                                <c:otherwise>

                                    <span class="pending">
                                        ${payment.status}
                                    </span>

                                </c:otherwise>

                            </c:choose>

                        </td>


                        <td>
                            ${payment.transactionId}
                        </td>

                        <td>
                            ${payment.paymentDate}
                        </td>

                        <td>
                            ${payment.failureReason}
                        </td>

                    </tr>

                </c:forEach>

                </tbody>

            </table>

        </c:otherwise>

    </c:choose>


    <a
            class="back"
            href="${pageContext.request.contextPath}/booking/list">

        Back to Bookings

    </a>

</div>

</body>

</html>