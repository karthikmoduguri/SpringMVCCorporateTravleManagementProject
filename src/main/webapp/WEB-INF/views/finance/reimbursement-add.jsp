<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="form"
           uri="http://www.springframework.org/tags/form" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Create Reimbursement</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f5f6fa;
        }

        .container {
            width: 600px;
            margin: 40px auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.08);
        }

        label {
            display: block;
            margin-top: 15px;
            font-weight: bold;
        }

        input,
        select {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            box-sizing: border-box;
        }

        button {
            margin-top: 25px;
            padding: 11px 20px;
            border: none;
            background: #16a34a;
            color: white;
            border-radius: 5px;
            cursor: pointer;
        }

        .info {
            background: #f1f5f9;
            padding: 12px;
            margin-top: 15px;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Create Reimbursement</h2>

    <form:form
            action="${pageContext.request.contextPath}/finance/reimbursement/add"
            method="post"
            modelAttribute="reimbursement">


        <label>Reimbursement ID</label>

        <form:input
                path="reimbursementId"
                readonly="true"/>


        <label>Expense</label>

        <form:select
                path="expenseId"
                required="true">

            <form:option
                    value=""
                    label="-- Select Expense --"/>

            <c:forEach
                    var="expense"
                    items="${expenses}">

                <form:option
                        value="${expense.expenseId}">

                    ${expense.expenseId}
                    -
                    ${expense.category}
                    -
                    ₹${expense.amount}

                </form:option>

            </c:forEach>

        </form:select>


        <div class="info">

            Select the expense for which you want
            to request reimbursement.

        </div>


        <label>Claimed Amount</label>

        <form:input
                path="claimedAmount"
                type="number"
                step="0.01"
                min="0.01"
                required="true"/>


        <label>Submitted Date</label>

        <form:input
                path="submittedDate"
                type="date"
                required="true"/>


        <label>Due Date</label>

        <form:input
                path="dueDate"
                type="date"
                required="true"/>


        <button type="submit">
            Submit Reimbursement
        </button>

    </form:form>


    <br>

    <a href="${pageContext.request.contextPath}/finance/reimbursement/list">
        Back to Reimbursements
    </a>

</div>

</body>

</html>