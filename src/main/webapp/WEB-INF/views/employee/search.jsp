<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<html>

<head>

    <title>Search Employee</title>

</head>

<body>

<h2>Search Employee</h2>

<hr>

<form action="${pageContext.request.contextPath}/employee/search/result"
      method="get">

    <label>Employee ID:</label>

    <input type="text"
           name="employeeId"
           required>

    <button type="submit">
        Search
    </button>

</form>

<br>

<c:if test="${not empty employee}">

    <h3>Employee Details</h3>

    <table border="1"
           cellpadding="8">

        <tr>
            <th>Employee ID</th>
            <td>${employee.userId}</td>
        </tr>

        <tr>
            <th>Username</th>
            <td>${employee.username}</td>
        </tr>

        <tr>
            <th>Name</th>
            <td>${employee.name}</td>
        </tr>

        <tr>
            <th>Email</th>
            <td>${employee.email}</td>
        </tr>

        <tr>
            <th>Mobile</th>
            <td>${employee.mobileNumber}</td>
        </tr>

        <tr>
            <th>Designation</th>
            <td>${employee.designation}</td>
        </tr>

        <tr>
            <th>Role</th>
            <td>${employee.role}</td>
        </tr>

        <tr>
            <th>Manager ID</th>
            <td>${employee.managerId}</td>
        </tr>

        <tr>
            <th>Department</th>

            <td>

                <c:if test="${not empty employee.department}">
                    ${employee.department.departmentName}
                </c:if>

            </td>

        </tr>

        <tr>
            <th>Status</th>

            <td>

                <c:choose>

                    <c:when test="${employee.active}">
                        Active
                    </c:when>

                    <c:otherwise>
                        Inactive
                    </c:otherwise>

                </c:choose>

            </td>

        </tr>

    </table>

    <br>

    <a href="${pageContext.request.contextPath}/employee/edit/${employee.userId}">
        Edit Employee
    </a>

    <br><br>

    <form action="${pageContext.request.contextPath}/employee/delete/${employee.userId}"
          method="post">

        <button type="submit">
            Deactivate Employee
        </button>

    </form>

</c:if>

<c:if test="${not empty param.employeeId and empty employee}">

    <p>
        Employee not found.
    </p>

</c:if>

<br>

<a href="${pageContext.request.contextPath}/employee/list">
    Employee List
</a>

</body>

</html>