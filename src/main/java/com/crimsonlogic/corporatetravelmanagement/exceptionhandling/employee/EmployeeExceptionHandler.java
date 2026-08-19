package com.crimsonlogic.corporatetravelmanagement.exceptionhandling.employee;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import javax.servlet.http.HttpServletRequest;

@ControllerAdvice
public class EmployeeExceptionHandler {

    // =========================================
    // DUPLICATE EMPLOYEE / MANAGER
    // =========================================

    @ExceptionHandler(DuplicateEmployeeException.class)
    public String handleDuplicateEmployee(
            DuplicateEmployeeException exception,
            HttpServletRequest request,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );

        if (request.getRequestURI()
                .contains("/manager/add")) {

            return "employee/manager-add";
        }

        return "employee/add";
    }

    // =========================================
    // EMPLOYEE NOT FOUND
    // =========================================

    @ExceptionHandler(EmployeeNotFoundException.class)
    public String handleEmployeeNotFound(
            EmployeeNotFoundException exception,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );

        return "employee/search";
    }

    // =========================================
    // VALIDATION / INVALID DATA
    // =========================================

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleInvalidData(
            IllegalArgumentException exception,
            Model model) {

        model.addAttribute(
                "error",
                exception.getMessage()
        );

        return "employee/add";
    }
}