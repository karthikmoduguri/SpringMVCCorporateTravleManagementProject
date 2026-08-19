<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Travel Request Details</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background: #f5f6fa;
        }

        .container {
            max-width: 900px;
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
            width: 220px;
            background: #1e293b;
            color: white;
            text-align: left;
            padding: 12px;
        }

        td {
            padding: 12px;
            border-bottom: 1px solid #ddd;
        }

        .actions {
            margin-top: 25px;
        }

        .btn,
        button {
            padding: 9px 15px;
            border: none;
            border-radius: 5px;
            text-decoration: none;
            color: white;
            cursor: pointer;
            margin-right: 8px;
        }

        .primary {
            background: #2563eb;
        }

        .success {
            background: #16a34a;
        }

        .danger {
            background: #dc2626;
        }

        .warning {
            background: #d97706;
        }

        .secondary {
            background: #64748b;
        }

        input {
            padding: 9px;
            width: 250px;
            margin-right: 8px;
        }

        .error {
            color: #dc2626;
            background: #fee2e2;
            padding: 10px;
            border-radius: 5px;
        }

        .success-message {
            color: #15803d;
            background: #dcfce7;
            padding: 10px;
            border-radius: 5px;
        }

        .section {
            margin-top: 25px;
            padding-top: 20px;
            border-top: 1px solid #ddd;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Travel Request Details</h2>


    <c:if test="${not empty error}">

        <div class="error">
            ${error}
        </div>

    </c:if>


    <c:if test="${not empty success}">

        <div class="success-message">
            ${success}
        </div>

    </c:if>


    <c:choose>

        <c:when test="${empty travelRequest}">

            <p>
                Travel request not found.
            </p>

        </c:when>


        <c:otherwise>


            <!-- ========================================= -->
            <!-- REQUEST DETAILS -->
            <!-- ========================================= -->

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
                    <th>Request Date</th>
                    <td>${travelRequest.requestDate}</td>
                </tr>

                <tr>
                    <th>Departure Date</th>
                    <td>${travelRequest.departureDate}</td>
                </tr>

                <tr>
                    <th>Return Date</th>
                    <td>${travelRequest.returnDate}</td>
                </tr>

                <tr>
                    <th>Trip Duration</th>
                    <td>${travelRequest.calculateTripDuration()} days</td>
                </tr>

                <tr>
                    <th>Estimated Cost</th>
                    <td>${travelRequest.estimatedCost}</td>
                </tr>

                <tr>
                    <th>Actual Cost</th>
                    <td>${travelRequest.actualCost}</td>
                </tr>

                <tr>
                    <th>Priority</th>
                    <td>${travelRequest.priority}</td>
                </tr>

                <tr>
                    <th>Status</th>
                    <td>${travelRequest.status}</td>
                </tr>

                <tr>
                    <th>Policy Violated</th>
                    <td>${travelRequest.policyViolated}</td>
                </tr>

                <tr>
                    <th>Cancellation Reason</th>
                    <td>${travelRequest.cancellationReason}</td>
                </tr>

            </table>


            <!-- ========================================= -->
            <!-- EMPLOYEE ACTIONS -->
            <!-- ========================================= -->

            <c:if test="${sessionScope.loggedInUser.role == 'EMPLOYEE'}">

                <c:if test="${travelRequest.status == 'PENDING'}">

                    <div class="section">

                        <h3>Employee Actions</h3>


                        <!-- Submit -->

                        <form
                                action="${pageContext.request.contextPath}/approval/submit/${travelRequest.requestId}"
                                method="post"
                                style="display:inline;">

                            <button
                                    type="submit"
                                    class="primary">

                                Submit For Approval

                            </button>

                        </form>


                        <!-- Edit -->

                        <a
                                class="btn warning"
                                href="${pageContext.request.contextPath}/travel/edit/${travelRequest.requestId}">

                            Edit

                        </a>


                        <!-- Cancel -->

                        <form
                                action="${pageContext.request.contextPath}/travel/cancel/${travelRequest.requestId}"
                                method="post"
                                style="display:inline;">

                            <input
                                    type="text"
                                    name="reason"
                                    placeholder="Cancellation reason"
                                    required/>

                            <button
                                    type="submit"
                                    class="danger">

                                Cancel

                            </button>

                        </form>

                    </div>

                </c:if>

            </c:if>


            <!-- ========================================= -->
            <!-- MANAGER / ADMIN ACTIONS -->
            <!-- ========================================= -->

            <c:if test="${sessionScope.loggedInUser.role == 'MANAGER'
                         or sessionScope.loggedInUser.role == 'ADMIN'}">

                <div class="section">

                    <h3>Approval Management</h3>


                    <!-- Pending approvals page -->

                    <a
                            class="btn warning"
                            href="${pageContext.request.contextPath}/approval/pending">

                        Pending Approvals

                    </a>


                    <!-- Approve / Reject only if pending -->

                    <c:if test="${travelRequest.status == 'PENDING'}">

                        <br><br>


                        <!-- APPROVE -->

                        <form
                                action="${pageContext.request.contextPath}/approval/approve/${travelRequest.requestId}"
                                method="post"
                                style="display:inline;">

                            <input
                                    type="text"
                                    name="remarks"
                                    placeholder="Approval remarks"
                                    required/>

                            <button
                                    type="submit"
                                    class="success">

                                Approve

                            </button>

                        </form>


                        <!-- REJECT -->

                        <form
                                action="${pageContext.request.contextPath}/approval/reject/${travelRequest.requestId}"
                                method="post"
                                style="display:inline;">

                            <input
                                    type="text"
                                    name="remarks"
                                    placeholder="Rejection remarks"
                                    required/>

                            <button
                                    type="submit"
                                    class="danger">

                                Reject

                            </button>

                        </form>

                    </c:if>

                </div>

            </c:if>


            <div class="section">

                <a
                        class="btn secondary"
                        href="${pageContext.request.contextPath}/travel/list">

                    Back to Travel Requests

                </a>

            </div>


        </c:otherwise>

    </c:choose>

</div>

</body>

</html>