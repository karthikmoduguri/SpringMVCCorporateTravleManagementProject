package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel;

public class InvalidTravelStatusException extends Exception {

    public InvalidTravelStatusException(String message) {
        super(message);
    }
}