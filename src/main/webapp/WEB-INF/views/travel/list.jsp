<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Travel Requests</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background: #f5f6fa;
            color: #222;
        }

        .container {
            max-width: 1400px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.1);
        }

        h2 {
            margin-bottom: 25px;
        }

        .actions {
            margin-bottom: 20px;
        }

        .btn,
        button {
            padding: 9px 14px;
            border: none;
            border-radius: 5px;
            text-decoration: none;
            cursor: pointer;
            background: #2563eb;
            color: white;
        }

        .btn-secondary {
            background: #64748b;
        }

        .btn-success {
            background: #16a34a;
        }

        .btn-warning {
            background: #d97706;
        }

        .btn-danger {
            background: #dc2626;
        }

        .error {
            color: #dc2626;
            background: #fee2e2;
            padding: 10px;
            border-radius: 5px;
            margin-bottom: 15px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
        }

        th {
            background: #1e293b;
            color: white;
            padding: 12px;
        }

        td {
            padding: 10px;
            border-bottom: 1px solid #ddd;
            text-align: center;
        }

        tr:hover {
            background: #f8fafc;
        }

        .status {
            font-weight: bold;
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

    <h2>Travel Requests</h2>


    <c:if test="${not empty error}">

        <div class="error">
            ${error}
        </div>

    </c:if>


    <!-- ================================================= -->
    <!-- COMMON ACTIONS -->
    <!-- ================================================= -->

    <div class="actions">

        <a class="btn"
           href="${pageContext.request.contextPath}/travel/add">
            Create Travel Request
        </a>

        <a class="btn btn-secondary"
           href="${pageContext.request.contextPath}/travel/search">
            Search Request
        </a>


        <!-- ============================================= -->
        <!-- MANAGER / ADMIN ONLY -->
        <!-- ============================================= -->

        <c:if test="${sessionScope.loggedInUser.role == 'MANAGER'
                     or sessionScope.loggedInUser.role == 'ADMIN'}">

            <a class="btn btn-warning"
               href="${pageContext.request.contextPath}/approval/pending">
                Pending Approvals
            </a>

        </c:if>

    </div>


    <table>

        <thead>

        <tr>

            <th>Request ID</th>
            <th>Employee ID</th>
            <th>Source</th>
            <th>Destination</th>
            <th>Purpose</th>
            <th>Departure</th>
            <th>Return</th>
            <th>Estimated Cost</th>
            <th>Priority</th>
            <th>Status</th>
            <th>Action</th>

        </tr>

        </thead>


        <tbody>

        <c:choose>

            <c:when test="${empty travelRequests}">

                <tr>

                    <td colspan="11">
                        No travel requests found.
                    </td>

                </tr>

            </c:when>


            <c:otherwise>

                <c:forEach
                        var="request"
                        items="${travelRequests}">

                    <tr>

                        <td>
                            ${request.requestId}
                        </td>

                        <td>
                            ${request.employeeId}
                        </td>

                        <td>
                            ${request.source}
                        </td>

                        <td>
                            ${request.destination}
                        </td>

                        <td>
                            ${request.purpose}
                        </td>

                        <td>
                            ${request.departureDate}
                        </td>

                        <td>
                            ${request.returnDate}
                        </td>

                        <td>
                            ${request.estimatedCost}
                        </td>

                        <td>
                            ${request.priority}
                        </td>

                        <td class="status">
                            ${request.status}
                        </td>

                        <td>

                            <a class="btn btn-secondary"
                               href="${pageContext.request.contextPath}/travel/view/${request.requestId}">
                                View
                            </a>


                            <!-- EDIT ONLY FOR PENDING -->

                            <c:if test="${request.status == 'PENDING'}">

                                <a class="btn"
                                   href="${pageContext.request.contextPath}/travel/edit/${request.requestId}">
                                    Edit
                                </a>

                            </c:if>

                        </td>

                    </tr>

                </c:forEach>

            </c:otherwise>

        </c:choose>

        </tbody>

    </table>


    <div class="navigation">

        <a href="${pageContext.request.contextPath}/travel/my">
            My Requests
        </a>

        <a href="${pageContext.request.contextPath}/travel/history">
            Travel History
        </a>

    </div>

</div>

</body>

</html>