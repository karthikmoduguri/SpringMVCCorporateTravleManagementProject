<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Department Management</title>
</head>

<body>

<h2>Department Management</h2>

<hr>

<!-- ========================= -->
<!-- ADD -->
<!-- ========================= -->

<a href="${pageContext.request.contextPath}/department/add">
    Add Department
</a>

<br><br>

<!-- ========================= -->
<!-- SEARCH -->
<!-- ========================= -->

<form action="${pageContext.request.contextPath}/department/search"
      method="get">

    <label>Department ID:</label>

    <input type="text"
           name="departmentId"
           placeholder="Example: DEP7K92A"
           required>

    <button type="submit">
        Search
    </button>

</form>

<br>

<!-- ========================= -->
<!-- DEPARTMENT TABLE -->
<!-- ========================= -->

<table border="1"
       cellpadding="8"
       cellspacing="0">

    <tr>
        <th>Department ID</th>
        <th>Name</th>
        <th>Location</th>
        <th>Travel Budget</th>
        <th>Active</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="department"
               items="${departments}">

        <tr>

            <td>
                ${department.departmentId}
            </td>

            <td>
                ${department.departmentName}
            </td>

            <td>
                ${department.location}
            </td>

            <td>
                ${department.travelBudget}
            </td>

            <td>
                ${department.active}
            </td>

            <td>

                <a href="${pageContext.request.contextPath}/department/edit/${department.departmentId}">
                    Edit
                </a>

                &nbsp;

                <form action="${pageContext.request.contextPath}/department/delete/${department.departmentId}"
                      method="post"
                      style="display:inline;">

                    <button type="submit">
                        Deactivate
                    </button>

                </form>

            </td>

        </tr>

    </c:forEach>

</table>

</body>
</html>