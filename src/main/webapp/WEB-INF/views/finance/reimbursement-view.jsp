<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>

<head>

    <title>Reimbursement Details</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f5f6fa;
        }

        .container {
            width: 650px;
            margin: 40px auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.08);
        }

        .row {
            display: flex;
            padding: 12px 0;
            border-bottom: 1px solid #eee;
        }

        .label {
            width: 42%;
            font-weight: bold;
        }

        .value {
            width: 58%;
        }

        .pending {
            color: #d97706;
            font-weight: bold;
        }

        .processed {
            color: green;
            font-weight: bold;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Reimbursement Details</h2>


    <c:choose>

        <c:when test="${empty reimbursement}">

            <p>
                Reimbursement not found or access denied.
            </p>

        </c:when>


        <c:otherwise>

            <div class="row">

                <div class="label">
                    Reimbursement ID
                </div>

                <div class="value">
                    ${reimbursement.reimbursementId}
                </div>

            </div>


            <div class="row">

                <div class="label">
                    Expense ID
                </div>

                <div class="value">
                    ${reimbursement.expenseId}
                </div>

            </div>


            <div class="row">

                <div class="label">
                    Employee ID
                </div>

                <div class="value">
                    ${reimbursement.employeeId}
                </div>

            </div>


            <div class="row">

                <div class="label">
                    Claimed Amount
                </div>

                <div class="value">
                    ${reimbursement.claimedAmount}
                </div>

            </div>


            <div class="row">

                <div class="label">
                    Approved Amount
                </div>

                <div class="value">
                    ${reimbursement.approvedAmount}
                </div>

            </div>


            <div class="row">

                <div class="label">
                    Submitted Date
                </div>

                <div class="value">
                    ${reimbursement.submittedDate}
                </div>

            </div>


            <div class="row">

                <div class="label">
                    Due Date
                </div>

                <div class="value">
                    ${reimbursement.dueDate}
                </div>

            </div>


            <div class="row">

                <div class="label">
                    Processed Date
                </div>

                <div class="value">
                    ${reimbursement.processedDate}
                </div>

            </div>


            <div class="row">

                <div class="label">
                    Payment Mode
                </div>

                <div class="value">
                    ${reimbursement.paymentMode}
                </div>

            </div>


            <div class="row">

                <div class="label">
                    Status
                </div>

                <div class="value">

                    <c:choose>

                        <c:when test="${reimbursement.status == 'PENDING'}">

                            <span class="pending">
                                PENDING
                            </span>

                        </c:when>

                        <c:otherwise>

                            <span class="processed">
                                ${reimbursement.status}
                            </span>

                        </c:otherwise>

                    </c:choose>

                </div>

            </div>

        </c:otherwise>

    </c:choose>


    <br>

    <a href="${pageContext.request.contextPath}/finance/reimbursement/list">

        Back to Reimbursements

    </a>

</div>

</body>

</html>