package com.crimsonlogic.corporatetravelmanagement.utility.common;

import java.time.LocalDate;

public class ValidationUtility {

    // Example: EMP001, TR001, VEN001
    public static boolean isValidId(String id) {

        return id != null &&
                id.matches("[A-Z]{2,5}[0-9]{3}");
    }


    // Allows alphabets and spaces
    public static boolean isValidName(String name) {

        return name != null &&
                name.matches("[A-Za-z ]{3,50}");
    }


    // Basic email validation
    public static boolean isValidEmail(String email) {

        return email != null &&
                email.matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
                );
    }


    // Indian 10-digit mobile number
    public static boolean isValidMobile(String mobile) {

        return mobile != null &&
                mobile.matches("[6-9][0-9]{9}");
    }


    // Positive amount validation
    public static boolean isValidAmount(double amount) {

        return amount > 0;
    }


    // Travel date validation
    public static boolean isValidTravelDates(
            LocalDate departureDate,
            LocalDate returnDate) {

        if (departureDate == null ||
                returnDate == null) {

            return false;
        }

        return !departureDate.isBefore(LocalDate.now())
                &&
                !returnDate.isBefore(departureDate);
    }
}