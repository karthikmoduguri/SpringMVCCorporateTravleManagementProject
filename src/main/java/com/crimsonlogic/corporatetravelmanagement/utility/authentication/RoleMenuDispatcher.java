package com.crimsonlogic.corporatetravelmanagement.utility.authentication;


import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.SessionManager;

public class RoleMenuDispatcher {

    private final AdminMenu adminMenu;
    private final ManagerMenu managerMenu;
    private final EmployeeMenu employeeMenu;

    public RoleMenuDispatcher(
            AdminMenu adminMenu,
            ManagerMenu managerMenu,
            EmployeeMenu employeeMenu) {

        this.adminMenu = adminMenu;
        this.managerMenu = managerMenu;
        this.employeeMenu = employeeMenu;
    }

    public void openMenu() {

        Role role =
                SessionManager.getCurrentUser().getRole();

        switch (role) {

            case ADMIN -> adminMenu.start();

            case MANAGER -> managerMenu.start();

            case EMPLOYEE -> employeeMenu.start();
        }
    }
}