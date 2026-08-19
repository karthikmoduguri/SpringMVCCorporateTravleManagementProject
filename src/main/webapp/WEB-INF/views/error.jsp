<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>

<head>

    <title>Error</title>

    <style>

        body {
            font-family: Arial;
            background: #f4f6f8;
            padding: 40px;
        }

        .container {
            width: 70%;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
        }

        .error {
            color: #dc3545;
            font-size: 18px;
        }

        a {
            text-decoration: none;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Something went wrong</h2>

    <p class="error">
        ${errorMessage}
    </p>

    <br>

    <a href="${pageContext.request.contextPath}/home">
        Back to Home
    </a>

</div>

</body>

</html>