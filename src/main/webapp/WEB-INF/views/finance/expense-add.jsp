<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="form"
           uri="http://www.springframework.org/tags/form" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Add Expense</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f5f6fa;
            margin: 0;
        }

        .container {
            width: 600px;
            margin: 40px auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.1);
        }

        h2 {
            margin-top: 0;
        }

        label {
            display: block;
            margin-top: 15px;
            font-weight: bold;
        }

        input,
        select,
        textarea {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            box-sizing: border-box;
        }

        textarea {
            height: 90px;
        }

        button {
            margin-top: 25px;
            padding: 11px 20px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        .back {
            margin-top: 20px;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Submit Expense</h2>

    <form:form
            action="${pageContext.request.contextPath}/finance/expense/add"
            method="post"
            modelAttribute="expense">


        <label>Expense ID</label>

        <form:input
                path="expenseId"
                readonly="true"/>


        <label>Travel Request</label>

        <form:select
                path="requestId"
                required="true">

            <form:option
                    value=""
                    label="-- Select Travel Request --"/>

            <c:forEach
                    var="request"
                    items="${travelRequests}">

                <form:option
                        value="${request.requestId}">

                    ${request.requestId}
                    -
                    ${request.source}
                    to
                    ${request.destination}

                </form:option>

            </c:forEach>

        </form:select>


        <label>Category</label>

        <form:input
                path="category"
                required="true"
                placeholder="Food / Hotel / Transport / Other"/>


        <label>Expense Date</label>

        <form:input
                path="expenseDate"
                type="date"
                required="true"/>


        <label>Amount</label>

        <form:input
                path="amount"
                type="number"
                step="0.01"
                min="0.01"
                required="true"/>


        <label>Description</label>

        <form:textarea
                path="description"
                required="true"/>


        <label>Receipt Number</label>

        <form:input
                path="receiptNumber"
                placeholder="Optional"/>


        <button type="submit">
            Submit Expense
        </button>

    </form:form>


    <div class="back">

        <a href="${pageContext.request.contextPath}/finance/menu">
            Back to Finance
        </a>

    </div>

</div>

</body>

</html>