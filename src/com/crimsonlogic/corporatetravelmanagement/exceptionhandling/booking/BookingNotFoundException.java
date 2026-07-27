package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking;

public class BookingNotFoundException extends Exception {

    public BookingNotFoundException(String message) {
        super(message);
    }
}