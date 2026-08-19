<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Payment Result</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            padding: 50px;
        }

        .container {
            width: 500px;
            margin: auto;
            background: white;
            padding: 35px;
            border-radius: 10px;
            text-align: center;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }

        .success {
            color: green;
        }

        .failure {
            color: red;
        }

        .transaction {
            background: #f1f3f5;
            padding: 15px;
            margin-top: 20px;
        }

        a {
            display: inline-block;
            margin: 15px 10px;
            text-decoration: none;
        }

    </style>

</head>

<body>

<div class="container">

    <c:choose>

        <c:when test="${result.success}">

            <h2 class="success">
                Payment Successful
            </h2>

            <p>
                ${result.message}
            </p>

            <c:if test="${not empty result.transactionId}">

                <div class="transaction">

                    <strong>
                        Transaction ID
                    </strong>

                    <br>

                    ${result.transactionId}

                </div>

            </c:if>

        </c:when>


        <c:otherwise>

            <h2 class="failure">
                Payment Failed
            </h2>

            <p>
                ${result.message}
            </p>

        </c:otherwise>

    </c:choose>


    <br>


    <a href="${pageContext.request.contextPath}/booking/view/${bookingId}">
        View Booking
    </a>


    <a href="${pageContext.request.contextPath}/payment/history">
        Payment History
    </a>


    <br>


    <a href="${pageContext.request.contextPath}/booking/list">
        Back to Bookings
    </a>

</div>

</body>

</html>