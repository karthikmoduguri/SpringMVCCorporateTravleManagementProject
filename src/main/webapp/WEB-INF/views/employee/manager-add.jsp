<%@ page contentType="text/html;charset=UTF-8" %>

<html>

<head>

    <title>Add Manager</title>

</head>

<body>

<h2>Add Manager</h2>

<hr>

<c:if test="${not empty error}">
    <p>${error}</p>
</c:if>

<form action="${pageContext.request.contextPath}/employee/manager/add"
      method="post">


    <label>Username:</label>

    <input type="text"
           name="username"
           required>

    <br><br>


    <label>Password:</label>

    <input type="password"
           name="password"
           required>

    <br><br>


    <label>Name:</label>

    <input type="text"
           name="name"
           required>

    <br><br>


    <label>Email:</label>

    <input type="email"
           name="email"
           required>

    <br><br>


    <label>Mobile Number:</label>

    <input type="text"
           name="mobileNumber"
           required>

    <br><br>


    <label>Designation:</label>

    <input type="text"
           name="designation"
           required>

    <br><br>


    <label>Department ID:</label>

    <input type="text"
           name="department.departmentId"
           required>

    <br><br>


    <button type="submit">
        Register Manager
    </button>

</form>

<br>

<a href="${pageContext.request.contextPath}/employee/list">
    Back to Employee List
</a>

</body>

</html>