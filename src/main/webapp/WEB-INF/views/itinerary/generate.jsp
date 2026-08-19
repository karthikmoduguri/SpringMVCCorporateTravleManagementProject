<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>

<html>

<head>

    <title>Generate Itinerary</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            padding: 30px;
        }

        .container {
            width: 550px;
            margin: 60px auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.08);
        }

        h2 {
            margin-bottom: 25px;
        }

        label {
            display: block;
            font-weight: bold;
            margin-bottom: 8px;
        }

        select {
            width: 100%;
            padding: 11px;
            margin-bottom: 20px;
            box-sizing: border-box;
        }

        button,
        .button {
            padding: 9px 16px;
            border: none;
            text-decoration: none;
            cursor: pointer;
            border-radius: 5px;
            color: white;
        }

        button {
            background: #198754;
        }

        .back {
            background: #6c757d;
            margin-left: 8px;
        }

        .empty {
            padding: 15px;
            background: #f8d7da;
            color: #842029;
            border-radius: 5px;
            margin-bottom: 20px;
        }

    </style>

</head>


<body>


<div class="container">


    <h2>
        Generate Itinerary
    </h2>


    <c:choose>


        <c:when test="${empty requestIds}">

            <div class="empty">

                No eligible bookings found.

                <br><br>

                An itinerary can be generated only
                for a travel request having at least
                one <b>BOOKED</b> booking.

            </div>


            <a
                    class="button back"
                    href="${pageContext.request.contextPath}/home">

                Back to Home

            </a>

        </c:when>


        <c:otherwise>


            <form
                    action="${pageContext.request.contextPath}/itinerary/generate"
                    method="post">


                <label>
                    Select Travel Request
                </label>


                <select
                        name="requestId"
                        required>


                    <option value="">
                        -- Select Travel Request --
                    </option>


                    <c:forEach
                            var="requestId"
                            items="${requestIds}">

                        <option value="${requestId}">

                            ${requestId}

                        </option>

                    </c:forEach>


                </select>


                <br>


                <button type="submit">

                    Generate Itinerary

                </button>


                <a
                        class="button back"
                        href="${pageContext.request.contextPath}/itinerary/list">

                    Back

                </a>


            </form>


        </c:otherwise>


    </c:choose>


</div>


</body>

</html>