<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Corporate Travel Management</title>

    <style>

        * {
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            margin: 0;
            background: #f5f6fa;
            color: #222;
        }

        /* =====================================================
           HEADER
           ===================================================== */

        .header {
            background: #1e293b;
            color: white;
            padding: 25px 40px;
        }

        .header h2 {
            margin: 0 0 8px 0;
        }

        .header p {
            margin: 5px 0;
        }

        /* =====================================================
           CONTAINER
           ===================================================== */

        .container {
            max-width: 1150px;
            margin: 40px auto;
            padding: 0 25px;
        }

        /* =====================================================
           WELCOME
           ===================================================== */

        .welcome {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.08);
            margin-bottom: 30px;
        }

        .welcome h2 {
            margin-top: 0;
        }

        /* =====================================================
           MODULES
           ===================================================== */

        .modules {
            display: grid;
            grid-template-columns:
                repeat(auto-fit, minmax(230px, 1fr));
            gap: 20px;
        }

        .module {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.08);
        }

        .module h3 {
            margin-top: 0;
            color: #1e293b;
        }

        .module p {
            color: #64748b;
            min-height: 45px;
            line-height: 1.5;
        }

        /* =====================================================
           BUTTONS
           ===================================================== */

        .btn {
            display: inline-block;
            padding: 10px 16px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .btn:hover {
            opacity: 0.9;
        }

        .btn-warning {
            background: #d97706;
        }

        .btn-success {
            background: #16a34a;
        }

        .btn-purple {
            background: #7c3aed;
        }

        .btn-dark {
            background: #475569;
        }

        /* =====================================================
           LOGOUT
           ===================================================== */

        .logout {
            margin-top: 30px;
        }

        .logout a {
            display: inline-block;
            padding: 10px 16px;
            background: #dc2626;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .logout a:hover {
            opacity: 0.9;
        }

    </style>

</head>


<body>


<!-- ===================================================== -->
<!-- HEADER -->
<!-- ===================================================== -->

<div class="header">

    <h2>
        Corporate Travel Management
    </h2>

    <p>
        Welcome,
        <strong>
            ${sessionScope.loggedInUser.username}
        </strong>
    </p>

    <p>
        Role:
        <strong>
            ${sessionScope.loggedInUser.role}
        </strong>
    </p>

</div>


<div class="container">


    <!-- ================================================= -->
    <!-- WELCOME -->
    <!-- ================================================= -->

    <div class="welcome">

        <h2>
            Dashboard
        </h2>

        <p>
            Login successful.
            Select a module below to continue.
        </p>

    </div>


    <div class="modules">


        <!-- =================================================
             ADMIN
             ================================================= -->

        <c:if test="${sessionScope.loggedInUser.role == 'ADMIN'}">


            <!-- EMPLOYEE MANAGEMENT -->

            <div class="module">

                <h3>
                    Employee Management
                </h3>

                <p>
                    Register, search, update and manage employees.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/employee/list">

                    Employees

                </a>

            </div>


            <!-- DEPARTMENT MANAGEMENT -->

            <div class="module">

                <h3>
                    Department Management
                </h3>

                <p>
                    Manage company departments.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/department/list">

                    Departments

                </a>

            </div>


            <!-- TRAVEL MANAGEMENT -->

            <div class="module">

                <h3>
                    Travel Management
                </h3>

                <p>
                    View and manage corporate travel requests.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/travel/list">

                    Travel Requests

                </a>

            </div>


            <!-- APPROVAL MANAGEMENT -->

            <div class="module">

                <h3>
                    Approval Management
                </h3>

                <p>
                    Review and process pending travel approvals.
                </p>

                <a class="btn btn-warning"
                   href="${pageContext.request.contextPath}/approval/pending">

                    Pending Approvals

                </a>

            </div>


            <!-- BOOKING MANAGEMENT -->

            <div class="module">

                <h3>
                    Booking Management
                </h3>

                <p>
                    Create, search, view and manage flight,
                    hotel and transport bookings.
                </p>

                <a class="btn btn-success"
                   href="${pageContext.request.contextPath}/booking/menu">

                    Booking Management

                </a>

            </div>


            <!-- ITINERARY MANAGEMENT -->

            <div class="module">

                <h3>
                    Itinerary Management
                </h3>

                <p>
                    View and manage generated travel itineraries.
                </p>

                <a class="btn btn-purple"
                   href="${pageContext.request.contextPath}/itinerary/list">

                    Itineraries

                </a>

            </div>


<!-- ================================================= -->
<!-- FINANCE MANAGEMENT -->
<!-- ================================================= -->

<div class="module">

    <h3>
        Finance Management
    </h3>

    <p>
        View and manage all employee expenses
        and reimbursement claims.
    </p>

    <a class="btn btn-dark"
       href="${pageContext.request.contextPath}/finance/menu">

        Finance Management

    </a>

</div>

            <!-- PAYMENT HISTORY -->

            <div class="module">

                <h3>
                    Payment Management
                </h3>

                <p>
                    View payment records and payment history.
                </p>

                <a class="btn btn-dark"
                   href="${pageContext.request.contextPath}/payment/history">

                    Payment History

                </a>

            </div>


            <!-- TRAVEL HISTORY -->

            <div class="module">

                <h3>
                    Travel History
                </h3>

                <p>
                    View completed and previous corporate trips.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/travel/history">

                    Travel History

                </a>

            </div>


        </c:if>


        <!-- =================================================
             MANAGER
             ================================================= -->

        <c:if test="${sessionScope.loggedInUser.role == 'MANAGER'}">


            <!-- EMPLOYEES -->

            <div class="module">

                <h3>
                    Employees
                </h3>

                <p>
                    View employees assigned to you.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/employee/list">

                    View Employees

                </a>

            </div>


            <!-- TRAVEL -->

            <div class="module">

                <h3>
                    Travel Management
                </h3>

                <p>
                    View travel requests of your employees.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/travel/list">

                    Travel Requests

                </a>

            </div>


            <!-- APPROVAL -->

            <div class="module">

                <h3>
                    Approval Management
                </h3>

                <p>
                    Review travel requests awaiting your approval.
                </p>

                <a class="btn btn-warning"
                   href="${pageContext.request.contextPath}/approval/pending">

                    Review Approvals

                </a>

            </div>


            <!-- BOOKINGS -->

            <div class="module">

                <h3>
                    Booking Management
                </h3>

                <p>
                    View and manage bookings related to
                    your employees' travel requests.
                </p>

                <a class="btn btn-success"
                   href="${pageContext.request.contextPath}/booking/menu">

                    Booking Management

                </a>

            </div>


            <!-- ITINERARIES -->

            <div class="module">

                <h3>
                    Itinerary Management
                </h3>

                <p>
                    View itineraries for your employees'
                    approved and booked trips.
                </p>

                <a class="btn btn-purple"
                   href="${pageContext.request.contextPath}/itinerary/list">

                    Itineraries

                </a>

            </div>

<!-- ================================================= -->
<!-- FINANCE MANAGEMENT -->
<!-- ================================================= -->

<div class="module">

    <h3>
        Finance Management
    </h3>

    <p>
        View expenses and reimbursement claims
        of your employees and process reimbursements.
    </p>

    <a class="btn btn-dark"
       href="${pageContext.request.contextPath}/finance/menu">

        Finance Management

    </a>

</div>
            <!-- PAYMENT HISTORY -->

            <div class="module">

                <h3>
                    Payment History
                </h3>

                <p>
                    View payment records related to
                    your employees' bookings.
                </p>

                <a class="btn btn-dark"
                   href="${pageContext.request.contextPath}/payment/history">

                    Payment History

                </a>

            </div>


            <!-- TRAVEL HISTORY -->

            <div class="module">

                <h3>
                    Travel History
                </h3>

                <p>
                    View previous travel requests and trips.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/travel/history">

                    Travel History

                </a>

            </div>


        </c:if>


        <!-- =================================================
             EMPLOYEE
             ================================================= -->

        <c:if test="${sessionScope.loggedInUser.role == 'EMPLOYEE'}">


            <!-- EMPLOYEE PROFILE -->

            <div class="module">

                <h3>
                    Employee Profile
                </h3>

                <p>
                    View your employee information.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/employee/list">

                    My Employee Details

                </a>

            </div>


            <!-- TRAVEL -->

            <div class="module">

                <h3>
                    Travel Management
                </h3>

                <p>
                    Create and manage your travel requests.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/travel/list">

                    Travel Requests

                </a>

            </div>


            <!-- MY REQUESTS -->

            <div class="module">

                <h3>
                    My Travel Requests
                </h3>

                <p>
                    View your submitted travel requests.
                </p>

                <a class="btn btn-success"
                   href="${pageContext.request.contextPath}/travel/my">

                    My Requests

                </a>

            </div>


            <!-- TRAVEL HISTORY -->

            <div class="module">

                <h3>
                    Travel History
                </h3>

                <p>
                    View your previous travel requests.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/travel/history">

                    Travel History

                </a>

            </div>


            <!-- BOOKING MANAGEMENT -->

            <div class="module">

                <h3>
                    Booking Management
                </h3>

                <p>
                    View and manage bookings for your
                    approved travel requests.
                </p>

                <a class="btn btn-success"
                   href="${pageContext.request.contextPath}/booking/menu">

                    My Bookings

                </a>

            </div>


            <!-- ITINERARY MANAGEMENT -->

            <div class="module">

                <h3>
                    Itinerary Management
                </h3>

                <p>
                    View itineraries generated for your
                    booked trips.
                </p>

                <a class="btn btn-purple"
                   href="${pageContext.request.contextPath}/itinerary/list">

                    My Itineraries

                </a>

            </div>


            <!-- PAYMENT HISTORY -->

            <div class="module">

                <h3>
                    Payment History
                </h3>

                <p>
                    View your booking payment history.
                </p>

                <a class="btn btn-dark"
                   href="${pageContext.request.contextPath}/payment/history">

                    Payment History

                </a>

            </div>


        <!-- ================================================= -->
        <!-- FINANCE MANAGEMENT -->
        <!-- ================================================= -->

        <div class="module">

            <h3>
                Finance Management
            </h3>

            <p>
                Submit travel expenses and manage
                your reimbursement claims.
            </p>

            <a class="btn btn-dark"
               href="${pageContext.request.contextPath}/finance/menu">

                Finance Management

            </a>

        </div>
        </c:if>


    </div>


    <!-- ================================================= -->
    <!-- LOGOUT -->
    <!-- ================================================= -->

    <div class="logout">

        <a href="${pageContext.request.contextPath}/auth/logout">

            Logout

        </a>

    </div>


</div>

</body>

</html>