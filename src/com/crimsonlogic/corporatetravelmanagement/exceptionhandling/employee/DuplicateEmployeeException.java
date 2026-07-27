package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.employee;

public class DuplicateEmployeeException extends Exception {

    public DuplicateEmployeeException(String message) {
        super(message);
    }
}
