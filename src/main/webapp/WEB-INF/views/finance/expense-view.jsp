<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>

<head>

    <title>Expense Details</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f5f6fa;
        }

        .container {
            width: 650px;
            margin: 40px auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.08);
        }

        .row {
            display: flex;
            padding: 12px 0;
            border-bottom: 1px solid #eee;
        }

        .label {
            width: 40%;
            font-weight: bold;
        }

        .value {
            width: 60%;
        }

        .back {
            margin-top: 25px;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Expense Details</h2>


    <c:choose>

        <c:when test="${empty expense}">

            <p>Expense not found or access denied.</p>

        </c:when>


        <c:otherwise>

            <div class="row">
                <div class="label">Expense ID</div>
                <div class="value">${expense.expenseId}</div>
            </div>

            <div class="row">
                <div class="label">Travel Request</div>
                <div class="value">${expense.requestId}</div>
            </div>

            <div class="row">
                <div class="label">Employee</div>
                <div class="value">${expense.employeeId}</div>
            </div>

            <div class="row">
                <div class="label">Category</div>
                <div class="value">${expense.category}</div>
            </div>

            <div class="row">
                <div class="label">Expense Date</div>
                <div class="value">${expense.expenseDate}</div>
            </div>

            <div class="row">
                <div class="label">Amount</div>
                <div class="value">${expense.amount}</div>
            </div>

            <div class="row">
                <div class="label">Description</div>
                <div class="value">${expense.description}</div>
            </div>

            <div class="row">
                <div class="label">Receipt Number</div>
                <div class="value">${expense.receiptNumber}</div>
            </div>

            <div class="row">
                <div class="label">Status</div>
                <div class="value">${expense.status}</div>
            </div>

            <div class="row">
                <div class="label">Reimbursed</div>

                <div class="value">

                    <c:choose>

                        <c:when test="${expense.reimbursed}">
                            Yes
                        </c:when>

                        <c:otherwise>
                            No
                        </c:otherwise>

                    </c:choose>

                </div>

            </div>

        </c:otherwise>

    </c:choose>


    <div class="back">

        <a href="${pageContext.request.contextPath}/finance/expense/list">
            Back to Expenses
        </a>

    </div>

</div>

</body>

</html>