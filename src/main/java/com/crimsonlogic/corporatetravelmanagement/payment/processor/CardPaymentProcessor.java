package com.crimsonlogic.corporatetravelmanagement.payment.processor;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.Payment;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.PaymentResult;

public class CardPaymentProcessor
        implements PaymentProcessor {

    @Override
    public PaymentResult process(
            Payment payment,
            String paymentReference) {

        if (paymentReference == null ||
                !paymentReference.matches(
                        "\\d{16}")) {

            return new PaymentResult(
                    false,
                    null,
                    "Invalid card number."
            );
        }

        return new PaymentResult(
                true,
                "TXN" +
                        System.currentTimeMillis(),
                "Card payment successful."
        );
    }
}