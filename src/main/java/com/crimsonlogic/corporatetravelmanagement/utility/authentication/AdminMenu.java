package com.crimsonlogic.corporatetravelmanagement.utility.authentication;

import com.crimsonlogic.corporatetravelmanagement.utility.booking.BookingUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.employee.EmployeeUtility;

import com.crimsonlogic.corporatetravelmanagement.utility.report.ReportUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.travel.TravelUtility;

public class AdminMenu {

    private final EmployeeUtility employeeUtility;
    private final TravelUtility travelUtility;
    private final BookingUtility bookingUtility;

    private final ReportUtility reportUtility;

    public AdminMenu(

            EmployeeUtility employeeUtility,

            TravelUtility travelUtility,

            BookingUtility bookingUtility,



            ReportUtility reportUtility) {

        this.employeeUtility = employeeUtility;
        this.travelUtility = travelUtility;
        this.bookingUtility = bookingUtility;

        this.reportUtility = reportUtility;
    }

    public void start() {

        int choice;

        do {

            System.out.println("\n========== ADMIN MENU ==========");

            System.out.println("1. Employee Management");
            System.out.println("2. Travel Management");
            System.out.println("3. Booking Management");
            System.out.println("4. Finance Management");
            System.out.println("5. Reports");
            System.out.println("0. Logout");

            choice =
                    InputUtility.readInt(
                            "Enter Choice : ");

            switch (choice) {

                case 1 ->
                        employeeUtility.employeeMenu();

//                case 2 ->
//                        travelUtility.travelMenu();

                case 3 ->
                        bookingUtility.bookingMenu();



                case 5 ->
                        reportUtility.reportMenu();

                case 0 ->
                        System.out.println("Logging out...");

                default ->
                        System.out.println("Invalid Choice.");
            }

        } while (choice != 0);

    }
}