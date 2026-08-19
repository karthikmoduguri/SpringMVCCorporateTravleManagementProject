package com.crimsonlogic.corporatetravelmanagement.utility.common;

import java.security.SecureRandom;

public final class IdGenerator {

    private static final SecureRandom RANDOM =
            new SecureRandom();

    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private static final int RANDOM_LENGTH = 6;

    private IdGenerator() {
    }

    // =========================================================
    // GENERIC ID GENERATOR
    // =========================================================

    private static String generateId(String prefix) {

        StringBuilder id =
                new StringBuilder(prefix);

        for (int i = 0; i < RANDOM_LENGTH; i++) {

            int index =
                    RANDOM.nextInt(
                            CHARACTERS.length()
                    );

            id.append(
                    CHARACTERS.charAt(index)
            );
        }

        return id.toString();
    }

    // =========================================================
    // EMPLOYEE
    // =========================================================

    public static String generateEmployeeId() {

        return generateId("EMP");
    }

    // =========================================================
    // MANAGER
    // =========================================================

    public static String generateManagerId() {

        return generateId("MAN");
    }

    // =========================================================
    // ADMIN
    // =========================================================

    public static String generateAdminId() {

        return generateId("ADM");
    }

    // =========================================================
    // DEPARTMENT
    // =========================================================

    public static String generateDepartmentId() {

        return generateId("DEP");
    }

    // =========================================================
    // TRAVEL REQUEST
    // =========================================================

    public static String generateTravelRequestId() {

        return generateId("TR");
    }

    // =========================================================
    // APPROVAL
    // =========================================================

    public static String generateApprovalId() {

        return generateId("APR");
    }

    // =========================================================
    // BOOKING
    // =========================================================

    public static String generateBookingId() {

        return generateId("BKG");
    }

    // =========================================================
    // EXPENSE
    // =========================================================

    public static String generateExpenseId() {

        return generateId("EXP");
    }

    // =========================================================
    // REIMBURSEMENT
    // =========================================================

    public static String generateReimbursementId() {

        return generateId("REI");
    }

    // =========================================================
    // ITINERARY
    // =========================================================

    public static String generateItineraryId() {

        return generateId("ITI");
    }

    // =========================================================
    // TRAVEL POLICY
    // =========================================================

    public static String generatePolicyId() {

        return generateId("POL");
    }


    // =========================================================
// TRANSACTION
// =========================================================

    public static String generateTransactionId() {

        return generateId("TXN");
    }

    public static String generatePaymentId(){
        return generateId("PAY");
    }

    public static String generateFlightNumber(
            String airlineCode) {

        return airlineCode.toUpperCase()
                + "-"
                + String.format(
                "%04d",
                RANDOM.nextInt(10000)
        );
    }
}