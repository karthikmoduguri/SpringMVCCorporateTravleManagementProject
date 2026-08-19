<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>

<head>

    <title>Corporate Travel Management - Login</title>

    <style>

        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            min-height: 100vh;

            font-family: Arial, Helvetica, sans-serif;

            background: linear-gradient(
                    135deg,
                    #eef2f7,
                    #dbe7f5
            );

            display: flex;
            justify-content: center;
            align-items: center;
        }


        /* =====================================================
           LOGIN CARD
           ===================================================== */

        .login-container {

            width: 400px;

            background: #ffffff;

            padding: 40px;

            border-radius: 12px;

            box-shadow:
                    0 8px 25px rgba(0, 0, 0, 0.12);

        }


        /* =====================================================
           HEADER
           ===================================================== */

        .header {
            text-align: center;

            margin-bottom: 30px;
        }

        .header h2 {
            margin: 0;

            color: #1f2937;

            font-size: 26px;
        }

        .header h3 {
            margin-top: 8px;

            margin-bottom: 0;

            color: #6b7280;

            font-size: 17px;

            font-weight: normal;
        }


        /* =====================================================
           FORM
           ===================================================== */

        .form-group {
            margin-bottom: 20px;
        }

        .form-group label {

            display: block;

            margin-bottom: 8px;

            color: #374151;

            font-size: 14px;

            font-weight: bold;
        }


        .form-group input {

            width: 100%;

            padding: 12px 13px;

            border: 1px solid #d1d5db;

            border-radius: 6px;

            font-size: 14px;

            outline: none;

            transition: border-color 0.2s,
                        box-shadow 0.2s;
        }


        .form-group input:focus {

            border-color: #2563eb;

            box-shadow:
                    0 0 0 3px rgba(
                            37,
                            99,
                            235,
                            0.12
                    );
        }


        /* =====================================================
           LOGIN BUTTON
           ===================================================== */

        .login-button {

            width: 100%;

            padding: 12px;

            border: none;

            border-radius: 6px;

            background: #2563eb;

            color: white;

            font-size: 15px;

            font-weight: bold;

            cursor: pointer;

            transition: background 0.2s;
        }

        .login-button:hover {

            background: #1d4ed8;
        }


        /* =====================================================
           ERROR MESSAGE
           ===================================================== */

        .error-message {

            margin-top: 20px;

            padding: 11px 13px;

            background: #fee2e2;

            color: #b91c1c;

            border: 1px solid #fecaca;

            border-radius: 6px;

            font-size: 14px;

            text-align: center;
        }


        /* =====================================================
           FOOTER
           ===================================================== */

        .footer {

            margin-top: 25px;

            text-align: center;

            font-size: 12px;

            color: #9ca3af;
        }

    </style>

</head>


<body>


<div class="login-container">


    <!-- =====================================================
         HEADER
         ===================================================== -->

    <div class="header">

        <h2>
            Corporate Travel Management
        </h2>

        <h3>
            Login
        </h3>

    </div>


    <!-- =====================================================
         LOGIN FORM
         ===================================================== -->

    <form
            action="${pageContext.request.contextPath}/auth/login"
            method="post">


        <div class="form-group">

            <label for="username">
                Username
            </label>

            <input
                    type="text"
                    id="username"
                    name="username"
                    placeholder="Enter your username"
                    required>

        </div>


        <div class="form-group">

            <label for="password">
                Password
            </label>

            <input
                    type="password"
                    id="password"
                    name="password"
                    placeholder="Enter your password"
                    required>

        </div>


        <button
                type="submit"
                class="login-button">

            Login

        </button>

    </form>


    <!-- =====================================================
         ERROR MESSAGE
         ===================================================== -->

    <c:if test="${not empty error}">

        <div class="error-message">

            ${error}

        </div>

    </c:if>


    <!-- =====================================================
         FOOTER
         ===================================================== -->

    <div class="footer">

        Corporate Travel Management System

    </div>


</div>


</body>

</html>