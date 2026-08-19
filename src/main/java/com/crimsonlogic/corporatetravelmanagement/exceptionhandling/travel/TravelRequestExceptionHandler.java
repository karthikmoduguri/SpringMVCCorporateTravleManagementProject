package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel;

import com.crimsonlogic.corporatetravelmanagement.authorization.AuthorizationException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import javax.servlet.http.HttpServletRequest;

@ControllerAdvice
public class TravelRequestExceptionHandler {


    @ExceptionHandler(InvalidDataException.class)
    public String handleInvalidData(
            InvalidDataException exception,
            HttpServletRequest request,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );


        String uri =
                request.getRequestURI();


        if (uri.contains("/update")) {
            return "travel/edit";
        }


        if (uri.contains("/cancel")) {
            return "travel/list";
        }


        return "travel/add";
    }


    @ExceptionHandler(InvalidTravelDateException.class)
    public String handleInvalidDate(
            InvalidTravelDateException exception,
            HttpServletRequest request,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );


        if (request.getRequestURI()
                .contains("/update")) {

            return "travel/edit";
        }


        return "travel/add";
    }


    @ExceptionHandler(TravelRequestNotFoundException.class)
    public String handleNotFound(
            TravelRequestNotFoundException exception,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );

        return "travel/search";
    }


    @ExceptionHandler(InvalidTravelStatusException.class)
    public String handleInvalidStatus(
            InvalidTravelStatusException exception,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );

        return "travel/list";
    }


    @ExceptionHandler(AuthorizationException.class)
    public String handleAuthorization() {

        return "redirect:/access-denied";
    }
}