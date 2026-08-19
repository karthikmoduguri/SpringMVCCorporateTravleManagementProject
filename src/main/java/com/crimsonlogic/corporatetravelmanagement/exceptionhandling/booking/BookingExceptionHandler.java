package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class BookingExceptionHandler {

    // =====================================================
    // BOOKING NOT FOUND
    // =====================================================

    @ExceptionHandler(BookingNotFoundException.class)
    public String handleBookingNotFound(
            BookingNotFoundException exception,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );

        return "booking/error";
    }

    // =====================================================
    // BOOKING FAILED
    // =====================================================

    @ExceptionHandler(BookingFailedException.class)
    public String handleBookingFailed(
            BookingFailedException exception,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );

        return "booking/error";
    }
}