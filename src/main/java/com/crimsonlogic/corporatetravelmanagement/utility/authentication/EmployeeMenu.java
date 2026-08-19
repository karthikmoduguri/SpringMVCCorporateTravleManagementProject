package com.crimsonlogic.corporatetravelmanagement.utility.authentication;

import com.crimsonlogic.corporatetravelmanagement.utility.booking.BookingUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;

import com.crimsonlogic.corporatetravelmanagement.utility.travel.TravelUtility;

public class EmployeeMenu {

    private final TravelUtility travelUtility;
    private final BookingUtility bookingUtility;


    public EmployeeMenu(

            TravelUtility travelUtility,

            BookingUtility bookingUtility

          ) {

        this.travelUtility = travelUtility;
        this.bookingUtility = bookingUtility;

    }

    public void start() {

        int choice;

        do {

            System.out.println("\n========== EMPLOYEE MENU ==========");

            System.out.println("1. Travel Management");
            System.out.println("2. Booking Management");
            System.out.println("3. Finance");
            System.out.println("0. Logout");

            choice =
                    InputUtility.readInt(
                            "Enter Choice : ");

            switch (choice) {

//                case 1 ->
//                        travelUtility.travelMenu();

                case 2 ->
                        bookingUtility.bookingMenu();


                case 0 ->
                        System.out.println("Logging out...");

                default ->
                        System.out.println("Invalid Choice.");
            }

        } while (choice != 0);

    }
}