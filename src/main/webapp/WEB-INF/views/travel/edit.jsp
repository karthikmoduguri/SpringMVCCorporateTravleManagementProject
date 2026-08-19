<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="form"
           uri="http://www.springframework.org/tags/form" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Edit Travel Request</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f5f6fa;
            margin: 40px;
        }

        .container {
            width: 650px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.1);
        }

        h2 {
            margin-bottom: 25px;
        }

        .info {
            background: #f1f5f9;
            padding: 15px;
            border-radius: 6px;
            margin-bottom: 20px;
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
            margin-top: 20px;
            padding: 10px 18px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 5px;
        }

        .error {
            color: #dc2626;
            background: #fee2e2;
            padding: 10px;
            border-radius: 5px;
        }

        .back {
            display: block;
            margin-top: 20px;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Edit Travel Request</h2>


    <c:if test="${not empty error}">

        <div class="error">
            ${error}
        </div>

    </c:if>


    <div class="info">

        <p>
            <strong>Request ID:</strong>
            ${travelRequest.requestId}
        </p>

        <p>
            <strong>Employee ID:</strong>
            ${travelRequest.employeeId}
        </p>

        <p>
            <strong>Source:</strong>
            ${travelRequest.source}
        </p>

        <p>
            <strong>Destination:</strong>
            ${travelRequest.destination}
        </p>

        <p>
            <strong>Purpose:</strong>
            ${travelRequest.purpose}
        </p>

        <p>
            <strong>Status:</strong>
            ${travelRequest.status}
        </p>

    </div>


    <form:form
            action="${pageContext.request.contextPath}/travel/update"
            method="post"
            modelAttribute="travelRequest">

        <form:hidden path="requestId"/>


        <label>Departure Date</label>

        <form:input
                path="departureDate"
                type="date"
                required="true"/>


        <label>Return Date</label>

        <form:input
                path="returnDate"
                type="date"
                required="true"/>


        <label>Estimated Cost</label>

        <form:input
                path="estimatedCost"
                type="number"
                step="0.01"
                min="0"
                required="true"/>


        <label>Actual Cost</label>

        <form:input
                path="actualCost"
                type="number"
                step="0.01"
                min="0"/>


        <label>Priority</label>

        <form:select path="priority">

            <form:option value="1"
                         label="Low"/>

            <form:option value="2"
                         label="Medium"/>

            <form:option value="3"
                         label="High"/>

        </form:select>


        <button type="submit">
            Update Travel Request
        </button>

    </form:form>


    <a class="back"
       href="${pageContext.request.contextPath}/travel/list">
        Back to Travel Requests
    </a>

</div>

</body>

</html>