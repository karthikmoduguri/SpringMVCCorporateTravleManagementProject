package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.payment;

public class PaymentNotFoundException
        extends PaymentException {

    public PaymentNotFoundException(
            String message) {

        super(message);
    }
}