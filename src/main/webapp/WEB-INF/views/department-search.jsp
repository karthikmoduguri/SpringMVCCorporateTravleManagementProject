<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Department Search</title>
</head>

<body>

<h2>Department Search Result</h2>

<c:if test="${empty department}">

    <p>
        Department not found.
    </p>

</c:if>

<c:if test="${not empty department}">

    <table border="1"
           cellpadding="8"
           cellspacing="0">

        <tr>
            <th>Department ID</th>
            <td>${department.departmentId}</td>
        </tr>

        <tr>
            <th>Department Name</th>
            <td>${department.departmentName}</td>
        </tr>

        <tr>
            <th>Location</th>
            <td>${department.location}</td>
        </tr>

        <tr>
            <th>Travel Budget</th>
            <td>${department.travelBudget}</td>
        </tr>

        <tr>
            <th>Active</th>
            <td>${department.active}</td>
        </tr>

    </table>

    <br>

    <a href="${pageContext.request.contextPath}/department/edit/${department.departmentId}">
        Edit Department
    </a>

</c:if>

<br><br>

<a href="${pageContext.request.contextPath}/department/list">
    Back to Department List
</a>

</body>
</html>