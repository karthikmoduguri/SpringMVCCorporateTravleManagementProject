package com.crimsonlogic.corporatetravelmanagement.utility.common;

import java.time.LocalDate;

public final class ValidationUtility {

    private ValidationUtility() {
    }

    // =========================================================
    // ID VALIDATION
    // =========================================================

    /*
     * Supports generated IDs such as:
     *
     * EMP7K92A
     * MANX82PQ
     * ADM91KLM
     * DEP6K4RT
     * TRP9Q27K
     * APR4P9LK
     * BKGX72QA
     * EXP91KLM
     * REI5Z8PQ
     * ITI3AB7X
     * POL8Q2MN
     */

    public static boolean isValidId(String id) {

        return id != null &&
                id.matches(
                        "(EMP|MAN|ADM|DEP|TR|APR|BKG|EXP|REI|ITI|POL)[A-Z0-9]{6}"
                );
    }

    // =========================================================
    // NAME
    // =========================================================

    public static boolean isValidName(String name) {

        return name != null &&
                name.matches(
                        "[A-Za-z]+(?:[ '-][A-Za-z]+)*"
                ) &&
                name.length() >= 2 &&
                name.length() <= 50;
    }

    // =========================================================
    // USERNAME
    // =========================================================

    public static boolean isValidUsername(
            String username) {

        return username != null &&
                username.matches(
                        "[A-Za-z][A-Za-z0-9._-]{4,29}"
                );
    }

    // =========================================================
    // PASSWORD
    // =========================================================

    /*
     * Minimum 8 characters
     * At least:
     * 1 uppercase
     * 1 lowercase
     * 1 digit
     * 1 special character
     */

    public static boolean isValidPassword(
            String password) {

        if (password == null ||
                password.length() < 8 ||
                password.length() > 72) {

            return false;
        }

        return password.matches(
                ".*[A-Z].*"
        )
                &&
                password.matches(
                        ".*[a-z].*"
                )
                &&
                password.matches(
                        ".*[0-9].*"
                )
                &&
                password.matches(
                        ".*[^A-Za-z0-9].*"
                );
    }

    // =========================================================
    // EMAIL
    // =========================================================

    public static boolean isValidEmail(
            String email) {

        return email != null &&
                email.matches(
                        "^[A-Za-z0-9.!#$%&'*+/=?^_`{|}~-]+"
                                + "@"
                                + "[A-Za-z0-9]"
                                + "(?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?"
                                + "(?:\\.[A-Za-z0-9]"
                                + "(?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)+$"
                );
    }

    // =========================================================
    // MOBILE
    // =========================================================

    public static boolean isValidMobile(
            String mobile) {

        return mobile != null &&
                mobile.matches("[6-9][0-9]{9}");
    }

    // =========================================================
    // AMOUNT
    // =========================================================

    public static boolean isValidAmount(
            double amount) {

        return Double.isFinite(amount)
                && amount > 0;
    }

    // =========================================================
    // TRAVEL DATES
    // =========================================================

    public static boolean isValidTravelDates(
            LocalDate departureDate,
            LocalDate returnDate) {

        if (departureDate == null ||
                returnDate == null) {

            return false;
        }

        return !departureDate.isBefore(
                LocalDate.now())
                &&
                !returnDate.isBefore(
                        departureDate);
    }
}