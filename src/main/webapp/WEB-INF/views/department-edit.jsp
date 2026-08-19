<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Edit Department</title>
</head>

<body>

<h2>Edit Department</h2>

<form action="${pageContext.request.contextPath}/department/update"
      method="post">

    <!-- ID should not be changed -->

    <label>Department ID:</label>

    <input type="text"
           name="departmentId"
           value="${department.departmentId}"
           readonly>

    <br><br>

    <label>Department Name:</label>

    <input type="text"
           name="departmentName"
           value="${department.departmentName}"
           required>

    <br><br>

    <label>Location:</label>

    <input type="text"
           name="location"
           value="${department.location}"
           required>

    <br><br>

    <label>Travel Budget:</label>

    <input type="number"
           name="travelBudget"
           value="${department.travelBudget}"
           step="0.01"
           min="0"
           required>

    <br><br>

    <label>Active:</label>

    <input type="checkbox"
           name="active"
           value="true"
           ${department.active ? 'checked' : ''}>

    <br><br>

    <button type="submit">
        Update Department
    </button>

</form>

<br>

<a href="${pageContext.request.contextPath}/department/list">
    Back to Department List
</a>

</body>
</html>