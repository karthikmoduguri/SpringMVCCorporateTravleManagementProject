package com.crimsonlogic.corporatetravelmanagement.utility.authentication;


import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.SessionManager;
import com.crimsonlogic.corporatetravelmanagement.utility.booking.BookingUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.employee.EmployeeUtility;

import com.crimsonlogic.corporatetravelmanagement.utility.report.ReportUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.travel.TravelUtility;

public class RoleMenu {

    private final EmployeeUtility employeeUtility;
    private final TravelUtility travelUtility;
    private final BookingUtility bookingUtility;

    private final ReportUtility reportUtility;

    public RoleMenu(

            EmployeeUtility employeeUtility,

            TravelUtility travelUtility,

            BookingUtility bookingUtility,


            ReportUtility reportUtility) {

        this.employeeUtility = employeeUtility;

        this.travelUtility = travelUtility;

        this.bookingUtility = bookingUtility;



        this.reportUtility = reportUtility;
    }

    public void openMenu() {

        Role role =
                SessionManager
                        .getCurrentUser()
                        .getRole();

        switch (role) {

            case ADMIN -> adminMenu();

            case MANAGER -> managerMenu();

            case EMPLOYEE -> employeeMenu();
        }
    }

    private void adminMenu() {

        employeeUtility.employeeMenu();

//        travelUtility.travelMenu();

        bookingUtility.bookingMenu();



        reportUtility.reportMenu();
    }

    private void managerMenu() {

//        travelUtility.travelMenu();

        bookingUtility.bookingMenu();

        reportUtility.reportMenu();
    }

    private void employeeMenu() {

//        travelUtility.travelMenu();

        bookingUtility.bookingMenu();


    }

}