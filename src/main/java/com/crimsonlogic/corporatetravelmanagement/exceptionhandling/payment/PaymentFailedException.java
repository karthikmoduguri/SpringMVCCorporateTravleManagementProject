package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.payment;

public class PaymentFailedException
        extends PaymentException {

    public PaymentFailedException(
            String message) {

        super(message);
    }
}