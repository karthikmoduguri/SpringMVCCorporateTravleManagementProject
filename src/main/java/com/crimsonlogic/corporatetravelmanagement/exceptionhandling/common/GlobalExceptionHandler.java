package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking.BookingFailedException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.booking.BookingNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.InvalidExpenseException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.ReimbursementException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelDateException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;

import org.springframework.ui.Model;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@ControllerAdvice
public class GlobalExceptionHandler {

    // =========================================================
    // FORM BINDING ERRORS
    // =========================================================

    @ExceptionHandler(BindException.class)
    public String handleBindException(
            BindException ex,
            Model model) {

        String message =
                "Invalid input. Please check the entered values.";

        if (ex.getBindingResult().hasFieldErrors()) {

            String field =
                    ex.getBindingResult()
                            .getFieldErrors()
                            .get(0)
                            .getField();

            message =
                    "Invalid value for field: "
                            + field;
        }

        model.addAttribute(
                "errorMessage",
                message
        );

        return "error";
    }


    // =========================================================
    // REQUEST PARAM / PATH VARIABLE TYPE MISMATCH
    // =========================================================

    @ExceptionHandler(
            MethodArgumentTypeMismatchException.class
    )
    public String handleTypeMismatch(
            MethodArgumentTypeMismatchException ex,
            Model model) {

        model.addAttribute(
                "errorMessage",
                "Invalid value for parameter: "
                        + ex.getName()
        );

        return "error";
    }


    // =========================================================
    // INVALID DATA
    // =========================================================

    @ExceptionHandler(InvalidDataException.class)
    public String handleInvalidData(
            InvalidDataException ex,
            Model model) {

        model.addAttribute(
                "errorMessage",
                ex.getMessage()
        );

        return "error";
    }


    // =========================================================
    // INVALID TRAVEL DATE
    // =========================================================

    @ExceptionHandler(InvalidTravelDateException.class)
    public String handleInvalidTravelDate(
            InvalidTravelDateException ex,
            Model model) {

        model.addAttribute(
                "errorMessage",
                ex.getMessage()
        );

        return "error";
    }


    // =========================================================
    // INVALID TRAVEL STATUS
    // =========================================================

    @ExceptionHandler(InvalidTravelStatusException.class)
    public String handleInvalidTravelStatus(
            InvalidTravelStatusException ex,
            Model model) {

        model.addAttribute(
                "errorMessage",
                ex.getMessage()
        );

        return "error";
    }


    // =========================================================
    // TRAVEL REQUEST NOT FOUND
    // =========================================================

    @ExceptionHandler(TravelRequestNotFoundException.class)
    public String handleTravelRequestNotFound(
            TravelRequestNotFoundException ex,
            Model model) {

        model.addAttribute(
                "errorMessage",
                ex.getMessage()
        );

        return "error";
    }


    // =========================================================
    // BOOKING NOT FOUND
    // =========================================================

    @ExceptionHandler(BookingNotFoundException.class)
    public String handleBookingNotFound(
            BookingNotFoundException ex,
            Model model) {

        model.addAttribute(
                "errorMessage",
                ex.getMessage()
        );

        return "error";
    }


    // =========================================================
    // BOOKING FAILED
    // =========================================================

    @ExceptionHandler(BookingFailedException.class)
    public String handleBookingFailed(
            BookingFailedException ex,
            Model model) {

        model.addAttribute(
                "errorMessage",
                ex.getMessage()
        );

        return "error";
    }


    // =========================================================
    // FALLBACK
    // =========================================================

    @ExceptionHandler(Exception.class)
    public String handleGeneralException(
            Exception ex,
            Model model) {

        model.addAttribute(
                "errorMessage",
                "Something went wrong while processing your request."
        );

        return "error";
    }


    // =========================================================
// FINANCE - INVALID EXPENSE
// =========================================================

    @ExceptionHandler(InvalidExpenseException.class)
    public String handleInvalidExpense(
            InvalidExpenseException ex,
            Model model) {

        model.addAttribute(
                "errorMessage",
                ex.getMessage()
        );

        return "error";
    }


// =========================================================
// FINANCE - REIMBURSEMENT
// =========================================================

    @ExceptionHandler(ReimbursementException.class)
    public String handleReimbursementException(
            ReimbursementException ex,
            Model model) {

        model.addAttribute(
                "errorMessage",
                ex.getMessage()
        );

        return "error";
    }
}