package com.crimsonlogic.corporatetravelmanagement.payment.processor;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.Payment;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.PaymentResult;

public class NetBankingPaymentProcessor
        implements PaymentProcessor {

    @Override
    public PaymentResult process(
            Payment payment,
            String paymentReference) {

        if (paymentReference == null ||
                paymentReference.trim().isEmpty()) {

            return new PaymentResult(
                    false,
                    null,
                    "Bank reference is required."
            );
        }

        return new PaymentResult(
                true,
                "TXN" +
                        System.currentTimeMillis(),
                "Net banking payment successful."
        );
    }
}