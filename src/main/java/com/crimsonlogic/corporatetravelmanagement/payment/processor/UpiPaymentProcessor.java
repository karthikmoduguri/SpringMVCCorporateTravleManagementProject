package com.crimsonlogic.corporatetravelmanagement.payment.processor;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.Payment;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.PaymentResult;

public class UpiPaymentProcessor
        implements PaymentProcessor {

    @Override
    public PaymentResult process(
            Payment payment,
            String paymentReference) {

        if (paymentReference == null ||
                !paymentReference.matches(
                        "[A-Za-z0-9._-]+@[A-Za-z]{2,}")) {

            return new PaymentResult(
                    false,
                    null,
                    "Invalid UPI ID."
            );
        }

        return new PaymentResult(
                true,
                "TXN" +
                        System.currentTimeMillis(),
                "UPI payment successful."
        );
    }
}