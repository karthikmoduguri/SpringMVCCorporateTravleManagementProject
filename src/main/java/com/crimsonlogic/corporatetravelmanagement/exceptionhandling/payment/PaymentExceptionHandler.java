package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.payment;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class PaymentExceptionHandler {

    // =====================================================
    // INVALID PAYMENT
    // =====================================================

    @ExceptionHandler(InvalidPaymentException.class)
    public String handleInvalidPayment(
            InvalidPaymentException exception,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );

        return "payment/error";
    }

    // =====================================================
    // PAYMENT FAILED
    // =====================================================

    @ExceptionHandler(PaymentFailedException.class)
    public String handlePaymentFailed(
            PaymentFailedException exception,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );

        return "payment/error";
    }

    // =====================================================
    // PAYMENT NOT FOUND
    // =====================================================

    @ExceptionHandler(PaymentNotFoundException.class)
    public String handlePaymentNotFound(
            PaymentNotFoundException exception,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );

        return "payment/error";
    }

    // =====================================================
    // BASE PAYMENT EXCEPTION
    // =====================================================

    @ExceptionHandler(PaymentException.class)
    public String handlePaymentException(
            PaymentException exception,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );

        return "payment/error";
    }
}