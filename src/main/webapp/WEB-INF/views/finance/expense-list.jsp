<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Expense List</title>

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
            box-shadow: 0 3px 12px rgba(0,0,0,0.08);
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

        .status {
            font-weight: bold;
        }

        .reimbursed {
            color: green;
        }

        .submitted {
            color: #d97706;
        }

        .btn {
            padding: 7px 12px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }

        .empty {
            padding: 25px;
            text-align: center;
            color: #64748b;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Expense List</h2>


    <c:choose>

        <c:when test="${empty expenses}">

            <div class="empty">
                No expenses available.
            </div>

        </c:when>


        <c:otherwise>

            <table>

                <thead>

                <tr>

                    <th>Expense ID</th>
                    <th>Request ID</th>
                    <th>Employee ID</th>
                    <th>Category</th>
                    <th>Date</th>
                    <th>Amount</th>
                    <th>Status</th>
                    <th>Reimbursed</th>
                    <th>Action</th>

                </tr>

                </thead>


                <tbody>

                <c:forEach
                        var="expense"
                        items="${expenses}">

                    <tr>

                        <td>
                            ${expense.expenseId}
                        </td>

                        <td>
                            ${expense.requestId}
                        </td>

                        <td>
                            ${expense.employeeId}
                        </td>

                        <td>
                            ${expense.category}
                        </td>

                        <td>
                            ${expense.expenseDate}
                        </td>

                        <td>
                            ${expense.amount}
                        </td>

                        <td class="status
                            ${expense.status == 'REIMBURSED'
                                ? 'reimbursed'
                                : 'submitted'}">

                            ${expense.status}

                        </td>

                        <td>

                            <c:choose>

                                <c:when test="${expense.reimbursed}">
                                    Yes
                                </c:when>

                                <c:otherwise>
                                    No
                                </c:otherwise>

                            </c:choose>

                        </td>

                        <td>

                            <a class="btn"
                               href="${pageContext.request.contextPath}/finance/expense/view/${expense.expenseId}">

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

    <a href="${pageContext.request.contextPath}/finance/menu">
        Back to Finance
    </a>

</div>

</body>

</html>