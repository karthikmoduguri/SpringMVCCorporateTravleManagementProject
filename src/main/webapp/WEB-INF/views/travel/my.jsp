<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>My Travel Requests</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background: #f5f6fa;
        }

        .container {
            max-width: 1200px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.1);
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th {
            background: #1e293b;
            color: white;
            padding: 12px;
        }

        td {
            padding: 10px;
            text-align: center;
            border-bottom: 1px solid #ddd;
        }

        .btn {
            padding: 7px 12px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }

        .navigation {
            margin-top: 25px;
        }

        .navigation a {
            margin-right: 15px;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>My Travel Requests</h2>


    <c:choose>

        <c:when test="${empty travelRequests}">

            <p>
                You have no travel requests.
            </p>

        </c:when>


        <c:otherwise>

            <table>

                <thead>

                <tr>

                    <th>Request ID</th>
                    <th>Source</th>
                    <th>Destination</th>
                    <th>Purpose</th>
                    <th>Departure</th>
                    <th>Return</th>
                    <th>Cost</th>
                    <th>Priority</th>
                    <th>Status</th>
                    <th>Action</th>

                </tr>

                </thead>


                <tbody>

                <c:forEach
                        var="request"
                        items="${travelRequests}">

                    <tr>

                        <td>${request.requestId}</td>

                        <td>${request.source}</td>

                        <td>${request.destination}</td>

                        <td>${request.purpose}</td>

                        <td>${request.departureDate}</td>

                        <td>${request.returnDate}</td>

                        <td>${request.estimatedCost}</td>

                        <td>${request.priority}</td>

                        <td>${request.status}</td>

                        <td>

                            <a class="btn"
                               href="${pageContext.request.contextPath}/travel/view/${request.requestId}">
                                View
                            </a>

                        </td>

                    </tr>

                </c:forEach>

                </tbody>

            </table>

        </c:otherwise>

    </c:choose>


    <div class="navigation">

        <a href="${pageContext.request.contextPath}/travel/add">
            Create New Request
        </a>

        <a href="${pageContext.request.contextPath}/travel/list">
            All Requests
        </a>

        <a href="${pageContext.request.contextPath}/travel/history">
            Travel History
        </a>

    </div>

</div>

</body>

</html>