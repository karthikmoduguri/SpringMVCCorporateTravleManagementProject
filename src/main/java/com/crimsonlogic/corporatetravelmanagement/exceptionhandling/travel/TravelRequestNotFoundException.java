package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel;

public class TravelRequestNotFoundException extends Exception {

    public TravelRequestNotFoundException(String message) {
        super(message);
    }
}