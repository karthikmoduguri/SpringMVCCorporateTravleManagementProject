package com.crimsonlogic.corporatetravelmanagement.payment.processor;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.Payment;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.PaymentResult;

public interface PaymentProcessor {

    PaymentResult process(
            Payment payment,
            String paymentReference);
}
