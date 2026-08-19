<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Make Payment</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            margin: 0;
            padding: 40px;
        }

        .container {
            width: 500px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            margin-bottom: 25px;
        }

        .booking-id {
            background: #f1f3f5;
            padding: 12px;
            margin-bottom: 20px;
            border-radius: 5px;
        }

        label {
            display: block;
            margin-top: 15px;
            margin-bottom: 6px;
            font-weight: bold;
        }

        input,
        select {
            width: 100%;
            padding: 10px;
            box-sizing: border-box;
        }

        button {
            width: 100%;
            padding: 12px;
            margin-top: 25px;
            border: none;
            cursor: pointer;
            font-weight: bold;
        }

        .pay-button {
            background: #198754;
            color: white;
        }

        .back {
            display: block;
            text-align: center;
            margin-top: 20px;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Booking Payment</h2>

    <div class="booking-id">

        <strong>Booking ID:</strong>

        ${bookingId}

    </div>


    <form
            action="${pageContext.request.contextPath}/payment/process"
            method="post">


        <input
                type="hidden"
                name="bookingId"
                value="${bookingId}"/>


        <label>
            Payment Method
        </label>

        <select
                name="paymentMethod"
                id="paymentMethod"
                required>

            <option value="">
                -- Select Payment Method --
            </option>

            <c:forEach
                    var="method"
                    items="${paymentMethods}">

                <option value="${method}">
                    ${method}
                </option>

            </c:forEach>

        </select>


        <label>
            Payment Details
        </label>

        <input
                type="text"
                name="paymentInput"
                id="paymentInput"
                placeholder="Enter payment details"
                required/>


        <button
                type="submit"
                class="pay-button">

            Proceed to Payment

        </button>

    </form>


    <a
            class="back"
            href="${pageContext.request.contextPath}/booking/list">

        Back to Bookings

    </a>

</div>


<script>

    const paymentMethod =
        document.getElementById("paymentMethod");

    const paymentInput =
        document.getElementById("paymentInput");


    paymentMethod.addEventListener(
        "change",
        function () {

            const method =
                this.value;


            if (method === "UPI") {

                paymentInput.placeholder =
                    "Enter UPI ID";

            }
            else if (method === "CARD") {

                paymentInput.placeholder =
                    "Enter card number";

            }
            else if (
                method === "NET_BANKING") {

                paymentInput.placeholder =
                    "Enter banking user ID";

            }
            else if (
                method === "WALLET") {

                paymentInput.placeholder =
                    "Enter wallet ID";

            }
            else {

                paymentInput.placeholder =
                    "Enter payment details";

            }

        }
    );

</script>

</body>

</html>