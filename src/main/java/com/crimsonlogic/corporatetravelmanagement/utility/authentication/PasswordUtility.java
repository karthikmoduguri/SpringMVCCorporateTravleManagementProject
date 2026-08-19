package com.crimsonlogic.corporatetravelmanagement.utility.authentication;

import org.mindrot.jbcrypt.BCrypt;

public final class PasswordUtility {

    private static final int WORK_FACTOR = 12;

    private PasswordUtility() {
    }

    // =========================================================
    // HASH PASSWORD
    // =========================================================

    public static String hashPassword(
            String plainPassword) {

        if (plainPassword == null ||
                plainPassword.isBlank()) {

            throw new IllegalArgumentException(
                    "Password cannot be empty."
            );
        }

        return BCrypt.hashpw(
                plainPassword,
                BCrypt.gensalt(WORK_FACTOR)
        );
    }


    // =========================================================
    // VERIFY PASSWORD
    // =========================================================

    public static boolean verifyPassword(
            String plainPassword,
            String hashedPassword) {

        if (plainPassword == null ||
                hashedPassword == null) {

            return false;
        }

        return BCrypt.checkpw(
                plainPassword,
                hashedPassword
        );
    }
}