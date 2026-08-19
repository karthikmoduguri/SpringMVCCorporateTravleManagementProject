<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Reimbursement List</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f5f6fa;
            margin: 0;
        }

        .container {
            max-width: 1200px;
            margin: 40px auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        th,
        td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: center;
        }

        th {
            background: #1e293b;
            color: white;
        }

        .pending {
            color: #d97706;
            font-weight: bold;
        }

        .processed {
            color: green;
            font-weight: bold;
        }

        .btn {
            padding: 7px 12px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }

        .process {
            background: #d97706;
        }

        .empty {
            text-align: center;
            padding: 25px;
            color: #64748b;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Reimbursement History</h2>


    <c:choose>

        <c:when test="${empty reimbursements}">

            <div class="empty">
                No reimbursements available.
            </div>

        </c:when>


        <c:otherwise>

            <table>

                <thead>

                <tr>

                    <th>Reimbursement ID</th>
                    <th>Expense ID</th>
                    <th>Employee ID</th>
                    <th>Claimed Amount</th>
                    <th>Approved Amount</th>
                    <th>Submitted Date</th>
                    <th>Due Date</th>
                    <th>Processed Date</th>
                    <th>Payment Mode</th>
                    <th>Status</th>
                    <th>Action</th>

                </tr>

                </thead>


                <tbody>

                <c:forEach
                        var="reimbursement"
                        items="${reimbursements}">

                    <tr>

                        <td>
                            ${reimbursement.reimbursementId}
                        </td>

                        <td>
                            ${reimbursement.expenseId}
                        </td>

                        <td>
                            ${reimbursement.employeeId}
                        </td>

                        <td>
                            ${reimbursement.claimedAmount}
                        </td>

                        <td>
                            ${reimbursement.approvedAmount}
                        </td>

                        <td>
                            ${reimbursement.submittedDate}
                        </td>

                        <td>
                            ${reimbursement.dueDate}
                        </td>

                        <td>
                            ${reimbursement.processedDate}
                        </td>

                        <td>
                            ${reimbursement.paymentMode}
                        </td>

                        <td>

                            <c:choose>

                                <c:when test="${reimbursement.status == 'PENDING'}">

                                    <span class="pending">
                                        PENDING
                                    </span>

                                </c:when>

                                <c:otherwise>

                                    <span class="processed">
                                        ${reimbursement.status}
                                    </span>

                                </c:otherwise>

                            </c:choose>

                        </td>

                        <td>

                            <a class="btn"
                               href="${pageContext.request.contextPath}/finance/reimbursement/view/${reimbursement.reimbursementId}">

                                View

                            </a>

                        </td>

                    </tr>

                </c:forEach>

                </tbody>

            </table>

        </c:otherwise>

    </c:choose>


    <br>


    <!-- Manager/Admin only -->

    <c:if test="${sessionScope.loggedInUser.role == 'MANAGER'
                 or sessionScope.loggedInUser.role == 'ADMIN'}">

        <a class="btn process"
           href="${pageContext.request.contextPath}/finance/reimbursement/process">

            Process Pending Reimbursements

        </a>

        <br><br>

    </c:if>


    <a href="${pageContext.request.contextPath}/finance/menu">
        Back to Finance
    </a>

</div>

</body>

</html>