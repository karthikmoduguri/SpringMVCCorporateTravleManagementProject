<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<html>

<head>

    <title>Employee List</title>

</head>

<body>

<h2>Employee Management</h2>

<hr>

<a href="${pageContext.request.contextPath}/employee/add">
    Add Employee
</a>

&nbsp;&nbsp;

<a href="${pageContext.request.contextPath}/employee/manager/add">
    Add Manager
</a>

&nbsp;&nbsp;

<a href="${pageContext.request.contextPath}/employee/search">
    Search Employee
</a>

&nbsp;&nbsp;

<a href="${pageContext.request.contextPath}/home">
    Home
</a>

&nbsp;&nbsp;

<a href="${pageContext.request.contextPath}/auth/logout">
    Logout
</a>

<hr>

<c:if test="${empty employees}">

    <p>No employees found.</p>

</c:if>

<c:if test="${not empty employees}">

<table border="1"
       cellpadding="8"
       cellspacing="0">

    <tr>

        <th>Employee ID</th>
        <th>Username</th>
        <th>Name</th>
        <th>Email</th>
        <th>Mobile</th>
        <th>Designation</th>
        <th>Role</th>
        <th>Manager ID</th>
        <th>Department</th>
        <th>Status</th>
        <th>Action</th>

    </tr>

    <c:forEach
            var="employee"
            items="${employees}">

        <tr>

            <td>
                ${employee.userId}
            </td>

            <td>
                ${employee.username}
            </td>

            <td>
                ${employee.name}
            </td>

            <td>
                ${employee.email}
            </td>

            <td>
                ${employee.mobileNumber}
            </td>

            <td>
                ${employee.designation}
            </td>

            <td>
                ${employee.role}
            </td>

            <td>
                ${employee.managerId}
            </td>

            <td>

                <c:if test="${not empty employee.department}">
                    ${employee.department.departmentName}
                </c:if>

            </td>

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

            <td>

                <a href="${pageContext.request.contextPath}/employee/edit/${employee.userId}">
                    Edit
                </a>

                <br><br>

                <form action="${pageContext.request.contextPath}/employee/delete/${employee.userId}"
                      method="post">

                    <button type="submit">
                        Deactivate
                    </button>

                </form>

            </td>

        </tr>

    </c:forEach>

</table>

</c:if>

</body>

</html>