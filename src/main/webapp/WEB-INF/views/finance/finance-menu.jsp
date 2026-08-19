<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Finance Management</title>

    <style>

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f5f6fa;
            color: #1e293b;
        }

        .header {
            background: #1e293b;
            color: white;
            padding: 25px 40px;
        }

        .header h2 {
            margin: 0 0 8px;
        }

        .container {
            max-width: 1100px;
            margin: 40px auto;
            padding: 0 25px;
        }

        .welcome {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.08);
            margin-bottom: 25px;
        }

        .modules {
            display: grid;
            grid-template-columns:
                repeat(auto-fit, minmax(250px, 1fr));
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
        }

        .module p {
            color: #64748b;
            min-height: 45px;
        }

        .btn {
            display: inline-block;
            padding: 10px 16px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            margin: 4px 0;
        }

        .btn-success {
            background: #16a34a;
        }

        .btn-warning {
            background: #d97706;
        }

        .btn:hover {
            opacity: 0.9;
        }

        .back {
            margin-top: 30px;
        }

    </style>

</head>

<body>

<div class="header">

    <h2>Finance Management</h2>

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

    <div class="welcome">

        <h2>Finance Module</h2>

        <p>
            Manage travel expenses and reimbursement requests.
        </p>

    </div>


    <div class="modules">


        <!-- ================================================= -->
        <!-- EMPLOYEE -->
        <!-- ================================================= -->

        <c:if test="${sessionScope.loggedInUser.role == 'EMPLOYEE'}">

            <div class="module">

                <h3>Submit Expense</h3>

                <p>
                    Submit an expense related to your approved travel.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/finance/expense/add">

                    Add Expense

                </a>

            </div>


            <div class="module">

                <h3>My Expenses</h3>

                <p>
                    View your submitted travel expenses.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/finance/expense/list">

                    Expense History

                </a>

            </div>


            <div class="module">

                <h3>Create Reimbursement</h3>

                <p>
                    Submit a reimbursement claim for your expenses.
                </p>

                <a class="btn btn-success"
                   href="${pageContext.request.contextPath}/finance/reimbursement/add">

                    Claim Reimbursement

                </a>

            </div>


            <div class="module">

                <h3>My Reimbursements</h3>

                <p>
                    View your reimbursement requests and status.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/finance/reimbursement/list">

                    Reimbursements

                </a>

            </div>

        </c:if>


        <!-- ================================================= -->
        <!-- MANAGER -->
        <!-- ================================================= -->

        <c:if test="${sessionScope.loggedInUser.role == 'MANAGER'}">

            <div class="module">

                <h3>Employee Expenses</h3>

                <p>
                    View expenses submitted by your employees.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/finance/expense/list">

                    View Expenses

                </a>

            </div>


            <div class="module">

                <h3>Reimbursements</h3>

                <p>
                    View reimbursement requests from your employees.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/finance/reimbursement/list">

                    View Reimbursements

                </a>

            </div>


            <div class="module">

                <h3>Process Reimbursement</h3>

                <p>
                    Approve and process pending reimbursement claims.
                </p>

                <a class="btn btn-warning"
                   href="${pageContext.request.contextPath}/finance/reimbursement/process">

                    Process Claims

                </a>

            </div>

        </c:if>


        <!-- ================================================= -->
        <!-- ADMIN -->
        <!-- ================================================= -->

        <c:if test="${sessionScope.loggedInUser.role == 'ADMIN'}">

            <div class="module">

                <h3>All Expenses</h3>

                <p>
                    View all corporate travel expenses.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/finance/expense/list">

                    View Expenses

                </a>

            </div>


            <div class="module">

                <h3>All Reimbursements</h3>

                <p>
                    View all reimbursement requests.
                </p>

                <a class="btn"
                   href="${pageContext.request.contextPath}/finance/reimbursement/list">

                    View Reimbursements

                </a>

            </div>


            <div class="module">

                <h3>Process Reimbursement</h3>

                <p>
                    Process pending reimbursement claims.
                </p>

                <a class="btn btn-warning"
                   href="${pageContext.request.contextPath}/finance/reimbursement/process">

                    Process Claims

                </a>

            </div>

        </c:if>

    </div>


    <div class="back">

        <a href="${pageContext.request.contextPath}/home">
            Back to Dashboard
        </a>

    </div>

</div>

</body>

</html>