<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Itinerary Management</title>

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

        .button {
            display: inline-block;
            padding: 8px 13px;
            margin: 3px;
            text-decoration: none;
            border-radius: 4px;
            color: white;
        }

        .generate {
            background: #198754;
        }

        .search {
            background: #0d6efd;
        }

        .view {
            background: #6c757d;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 25px;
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

        .segment {
            font-weight: bold;
        }

        .empty {
            margin-top: 20px;
            padding: 20px;
            background: #f8f9fa;
            border: 1px solid #ddd;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>
        Itinerary Management
    </h2>


    <!-- ===================================================== -->
    <!-- ACTIONS -->
    <!-- ===================================================== -->

    <p>

        <a
                class="button generate"
                href="${pageContext.request.contextPath}/itinerary/generate">

            Generate Itinerary

        </a>


        <a
                class="button search"
                href="${pageContext.request.contextPath}/itinerary/search">

            Search Itinerary

        </a>

    </p>


    <!-- ===================================================== -->
    <!-- EMPTY -->
    <!-- ===================================================== -->

    <c:if test="${empty itineraries}">

        <div class="empty">

            No itineraries found.

        </div>

    </c:if>


    <!-- ===================================================== -->
    <!-- LIST -->
    <!-- ===================================================== -->

    <c:if test="${not empty itineraries}">

        <table>

            <thead>

            <tr>

                <th>Itinerary ID</th>

                <th>Travel Request ID</th>

                <th>Generated Date</th>

                <th>Segments</th>

                <th>Actions</th>

            </tr>

            </thead>


            <tbody>

            <c:forEach
                    var="itinerary"
                    items="${itineraries}">

                <tr>

                    <td>
                        ${itinerary.itineraryId}
                    </td>

                    <td>
                        ${itinerary.requestId}
                    </td>

                    <td>
                        ${itinerary.generatedDate}
                    </td>

                    <td>

                        <span class="segment">

                            ${itinerary.segments.size()}

                        </span>

                    </td>

                    <td>

                        <a
                                class="button view"
                                href="${pageContext.request.contextPath}/itinerary/view/${itinerary.itineraryId}">

                            View

                        </a>

                    </td>

                </tr>

            </c:forEach>

            </tbody>

        </table>

    </c:if>


    <br>


    <a
            href="${pageContext.request.contextPath}/home">

        Home

    </a>

</div>

</body>

</html>