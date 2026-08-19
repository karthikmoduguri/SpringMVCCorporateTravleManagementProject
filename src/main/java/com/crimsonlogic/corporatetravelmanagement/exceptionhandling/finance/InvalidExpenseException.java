package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance;

public class InvalidExpenseException extends Exception {

    public InvalidExpenseException(String message) {
        super(message);
    }
}