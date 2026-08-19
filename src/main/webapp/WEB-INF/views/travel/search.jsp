<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Search Travel Request</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background: #f5f6fa;
        }

        .container {
            max-width: 800px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.1);
        }

        input {
            padding: 10px;
            width: 300px;
        }

        button {
            padding: 10px 18px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        table {
            margin-top: 25px;
            width: 100%;
            border-collapse: collapse;
        }

        th,
        td {
            padding: 10px;
            border: 1px solid #ddd;
        }

        th {
            background: #1e293b;
            color: white;
        }

        .error {
            color: #dc2626;
            background: #fee2e2;
            padding: 10px;
            margin-bottom: 15px;
        }

        .view {
            padding: 7px 12px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }

        .back {
            display: block;
            margin-top: 25px;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Search Travel Request</h2>


    <c:if test="${not empty error}">

        <div class="error">
            ${error}
        </div>

    </c:if>


    <form
            action="${pageContext.request.contextPath}/travel/search/result"
            method="get">

        <label>
            Request ID:
        </label>

        <input
                type="text"
                name="requestId"
                required/>

        <button type="submit">
            Search
        </button>

    </form>


    <c:if test="${not empty travelRequest}">

        <table>

            <tr>
                <th>Request ID</th>
                <td>${travelRequest.requestId}</td>
            </tr>

            <tr>
                <th>Employee ID</th>
                <td>${travelRequest.employeeId}</td>
            </tr>

            <tr>
                <th>Source</th>
                <td>${travelRequest.source}</td>
            </tr>

            <tr>
                <th>Destination</th>
                <td>${travelRequest.destination}</td>
            </tr>

            <tr>
                <th>Purpose</th>
                <td>${travelRequest.purpose}</td>
            </tr>

            <tr>
                <th>Departure</th>
                <td>${travelRequest.departureDate}</td>
            </tr>

            <tr>
                <th>Return</th>
                <td>${travelRequest.returnDate}</td>
            </tr>

            <tr>
                <th>Estimated Cost</th>
                <td>${travelRequest.estimatedCost}</td>
            </tr>

            <tr>
                <th>Priority</th>
                <td>${travelRequest.priority}</td>
            </tr>

            <tr>
                <th>Status</th>
                <td>${travelRequest.status}</td>
            </tr>

        </table>


        <br>

        <a class="view"
           href="${pageContext.request.contextPath}/travel/view/${travelRequest.requestId}">
            View Full Request
        </a>

    </c:if>


    <a class="back"
       href="${pageContext.request.contextPath}/travel/list">
        Back to Travel Requests
    </a>

</div>

</body>

</html>