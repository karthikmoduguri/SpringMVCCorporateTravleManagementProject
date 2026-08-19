<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Pending Approvals</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background: #f5f6fa;
        }

        .container {
            max-width: 1100px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.1);
        }

        .info {
            background: #fef3c7;
            padding: 12px;
            border-radius: 6px;
            margin-bottom: 20px;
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

        .view {
            padding: 8px 12px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }

        .back {
            display: block;
            margin-top: 25px;
        }

        .error {
            color: #dc2626;
            background: #fee2e2;
            padding: 10px;
            border-radius: 5px;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Pending Travel Approvals</h2>


    <div class="info">

        <strong>
            Logged-in Role:
        </strong>

        ${sessionScope.loggedInUser.role}

        <br>

        <c:choose>

            <c:when test="${sessionScope.loggedInUser.role == 'MANAGER'}">

                Showing travel requests awaiting
                your approval.

            </c:when>

            <c:when test="${sessionScope.loggedInUser.role == 'ADMIN'}">

                Showing all pending travel approvals.

            </c:when>

        </c:choose>

    </div>


    <c:if test="${not empty error}">

        <div class="error">
            ${error}
        </div>

    </c:if>


    <c:choose>

        <c:when test="${empty approvals}">

            <p>
                No pending approvals found.
            </p>

        </c:when>


        <c:otherwise>

            <table>

                <thead>

                <tr>

                    <th>Approval ID</th>
                    <th>Request ID</th>
                    <th>Approver ID</th>
                    <th>Priority</th>
                    <th>Status</th>
                    <th>Requested At</th>
                    <th>Action</th>

                </tr>

                </thead>


                <tbody>

                <c:forEach
                        var="approval"
                        items="${approvals}">

                    <tr>

                        <td>
                            ${approval.approvalId}
                        </td>

                        <td>
                            ${approval.requestId}
                        </td>

                        <td>
                            ${approval.approverId}
                        </td>

                        <td>
                            ${approval.priority}
                        </td>

                        <td>
                            ${approval.status}
                        </td>

                        <td>
                            ${approval.requestedAt}
                        </td>

                        <td>

                            <a
                                    class="view"
                                    href="${pageContext.request.contextPath}/travel/view/${approval.requestId}">

                                View Request

                            </a>

                        </td>

                    </tr>

                </c:forEach>

                </tbody>

            </table>

        </c:otherwise>

    </c:choose>


    <a
            class="back"
            href="${pageContext.request.contextPath}/travel/list">

        Back to Travel Requests

    </a>

</div>

</body>

</html>