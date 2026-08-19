package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance;

public class BudgetExceededException extends Exception {

    public BudgetExceededException(String message) {
        super(message);
    }
}
