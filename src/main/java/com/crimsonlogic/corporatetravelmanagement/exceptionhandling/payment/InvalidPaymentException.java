package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.payment;

public class InvalidPaymentException
        extends PaymentException {

    public InvalidPaymentException(
            String message) {

        super(message);
    }
}