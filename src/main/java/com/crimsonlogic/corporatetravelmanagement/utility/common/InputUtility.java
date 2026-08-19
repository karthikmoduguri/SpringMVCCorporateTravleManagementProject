package com.crimsonlogic.corporatetravelmanagement.utility.common;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class InputUtility {

    private static final Scanner scanner =
            new Scanner(System.in);


    public static String readString(String message) {

        System.out.print(message);

        return scanner.nextLine().trim();
    }


    public static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(
                        scanner.nextLine().trim()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }


    public static double readDouble(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Double.parseDouble(
                        scanner.nextLine().trim()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid amount."
                );
            }
        }
    }


    public static LocalDate readDate(String message) {

        while (true) {

            try {

                System.out.print(
                        message + " (yyyy-MM-dd): "
                );

                return LocalDate.parse(
                        scanner.nextLine().trim()
                );

            } catch (Exception e) {

                System.out.println(
                        "Invalid date. Use yyyy-MM-dd."
                );
            }
        }
    }


    public static LocalDateTime readDateTime(
            String message) {

        while (true) {

            try {

                System.out.print(
                        message +
                                " (yyyy-MM-ddTHH:mm): "
                );

                return LocalDateTime.parse(
                        scanner.nextLine().trim()
                );

            } catch (Exception e) {

                System.out.println(
                        "Invalid date/time. " +
                                "Use yyyy-MM-ddTHH:mm"
                );
            }
        }
    }
}