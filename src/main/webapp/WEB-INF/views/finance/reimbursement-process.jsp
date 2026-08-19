<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Process Reimbursement</title>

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

        label {
            display: block;
            margin-top: 18px;
            font-weight: bold;
        }

        select,
        input {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            box-sizing: border-box;
        }

        button {
            margin-top: 25px;
            padding: 11px 20px;
            background: #16a34a;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        .info {
            background: #f1f5f9;
            padding: 15px;
            margin-top: 15px;
            border-radius: 5px;
        }

        .empty {
            padding: 20px;
            text-align: center;
            color: #64748b;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Process Reimbursement</h2>


    <c:choose>

        <c:when test="${empty reimbursements}">

            <div class="empty">

                No pending reimbursements are available.

            </div>

        </c:when>


        <c:otherwise>


            <form
                    action="${pageContext.request.contextPath}/finance/reimbursement/process"
                    method="post">


                <label>
                    Select Reimbursement
                </label>


                <select
                        name="reimbursementId"
                        required>

                    <option value="">
                        -- Select Pending Reimbursement --
                    </option>


                    <c:forEach
                            var="reimbursement"
                            items="${reimbursements}">

                        <option
                                value="${reimbursement.reimbursementId}">

                            ${reimbursement.reimbursementId}
                            -
                            Employee:
                            ${reimbursement.employeeId}
                            -
                            Expense:
                            ${reimbursement.expenseId}
                            -
                            Claimed:
                            ${reimbursement.claimedAmount}

                        </option>

                    </c:forEach>

                </select>


                <div class="info">

                    Select the reimbursement request
                    you want to process.

                </div>


                <label>
                    Approved Amount
                </label>

                <input
                        type="number"
                        name="approvedAmount"
                        step="0.01"
                        min="0.01"
                        required
                        placeholder="Enter approved amount"/>


                <label>
                    Payment Mode
                </label>

                <select
                        name="paymentMode"
                        required>

                    <option value="">
                        -- Select Payment Mode --
                    </option>

                    <option value="BANK_TRANSFER">
                        Bank Transfer
                    </option>

                    <option value="UPI">
                        UPI
                    </option>

                    <option value="CASH">
                        Cash
                    </option>

                    <option value="CHEQUE">
                        Cheque
                    </option>

                </select>


                <button type="submit">

                    Process Reimbursement

                </button>


            </form>

        </c:otherwise>

    </c:choose>


    <br>

    <a href="${pageContext.request.contextPath}/finance/reimbursement/list">

        Back to Reimbursements

    </a>

</div>

</body>

</html>