<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Add Department</title>
</head>

<body>

<h2>Add Department</h2>

<form action="${pageContext.request.contextPath}/department/add"
      method="post">

    <div>
        <label>Department ID:</label>

        <input type="text"
               name="departmentId"
               placeholder="Example: DEP7K92A"
               required>
    </div>

    <br>

    <div>
        <label>Department Name:</label>

        <input type="text"
               name="departmentName"
               required>
    </div>

    <br>

    <div>
        <label>Location:</label>

        <input type="text"
               name="location"
               required>
    </div>

    <br>

    <div>
        <label>Travel Budget:</label>

        <input type="number"
               name="travelBudget"
               step="0.01"
               min="0"
               required>
    </div>

    <br>

    <div>
        <label>Active:</label>

        <input type="checkbox"
               name="active"
               value="true"
               checked>
    </div>

    <br>

    <button type="submit">
        Add Department
    </button>

</form>

<br>

<a href="${pageContext.request.contextPath}/department/list">
    Back to Department List
</a>

</body>
</html>