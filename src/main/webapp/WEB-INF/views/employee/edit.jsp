<%@ page contentType="text/html;charset=UTF-8" %>

<html>

<head>

    <title>Edit Employee</title>

</head>

<body>

<h2>Edit Employee</h2>

<hr>

<c:if test="${not empty error}">
    <p>${error}</p>
</c:if>

<form action="${pageContext.request.contextPath}/employee/update"
      method="post">

    <!-- ID cannot be changed -->

    <input type="hidden"
           name="userId"
           value="${employee.userId}">


    <label>Employee ID:</label>

    <input type="text"
           value="${employee.userId}"
           readonly>

    <br><br>


    <label>Username:</label>

    <input type="text"
           value="${employee.username}"
           readonly>

    <br><br>


    <label>Name:</label>

    <input type="text"
           name="name"
           value="${employee.name}"
           required>

    <br><br>


    <label>Email:</label>

    <input type="email"
           name="email"
           value="${employee.email}"
           required>

    <br><br>


    <label>Mobile Number:</label>

    <input type="text"
           name="mobileNumber"
           value="${employee.mobileNumber}"
           required>

    <br><br>


    <label>Designation:</label>

    <input type="text"
           name="designation"
           value="${employee.designation}"
           required>

    <br><br>


    <label>Manager ID:</label>

    <input type="text"
           name="managerId"
           value="${employee.managerId}"
           required>

    <br><br>


    <label>Department ID:</label>

    <input type="text"
           name="department.departmentId"
           value="${employee.department.departmentId}"
           required>

    <br><br>


    <button type="submit">
        Update Employee
    </button>

</form>

<br>

<a href="${pageContext.request.contextPath}/employee/list">
    Back to Employee List
</a>

</body>

</html>