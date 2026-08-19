package com.crimsonlogic.corporatetravelmanagement.utility.employee;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Department;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Manager;
import com.crimsonlogic.corporatetravelmanagement.service.employee.DepartmentService;
import com.crimsonlogic.corporatetravelmanagement.service.employee.EmployeeService;
import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import java.util.Collection;
import java.util.List;

import com.crimsonlogic.corporatetravelmanagement.utility.common.TablePrinter;
import com.crimsonlogic.corporatetravelmanagement.utility.common.PaginationUtility;
public class EmployeeUtility {

    private final EmployeeService employeeService;

    private final DepartmentService departmentService;


    public EmployeeUtility(
            EmployeeService employeeService,
            DepartmentService departmentService) {

        this.employeeService = employeeService;
        this.departmentService = departmentService;
    }


    // =========================================================
    // EMPLOYEE MANAGEMENT MENU
    // =========================================================

    public void employeeMenu() {

        int choice;

        do {

            System.out.println(
                    "\n========== EMPLOYEE MANAGEMENT =========="
            );

            System.out.println("1. Add Department");
            System.out.println("2. View Departments");
            System.out.println("3. Register Manager");
            System.out.println("4. Register Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. View All Employees");
            System.out.println("7. Update Employee Contact");
            System.out.println("8. Delete Employee");
            System.out.println("0. Back");

            choice =
                    InputUtility.readInt(
                            "Enter choice: "
                    );

            switch (choice) {

                case 1 ->
                        addDepartment();

                case 2 ->
                        viewDepartments();

                case 3 ->
                        registerManager();

                case 4 ->
                        registerEmployee();

                case 5 ->
                        searchEmployee();

//                case 6 ->
//                        viewAllEmployees();

                case 7 ->
                        updateEmployeeContact();

                case 8 ->
                        deleteEmployee();

                case 0 ->
                        System.out.println(
                                "Returning..."
                        );

                default ->
                        System.out.println(
                                "Invalid choice."
                        );
            }

        } while (choice != 0);
    }


    // =========================================================
    // ADD DEPARTMENT
    // =========================================================

    private void addDepartment() {

        try {

            String departmentId =
                    IdGenerator.generateDepartmentId();

            System.out.println(
                    "Generated Department ID : "
                            + departmentId
            );


            String departmentName =
                    InputUtility.readString(
                            "Enter Department Name: "
                    );


            if (!ValidationUtility.isValidName(
                    departmentName)) {

                System.out.println(
                        "Invalid department name."
                );

                return;
            }


            String location =
                    InputUtility.readString(
                            "Enter Location: "
                    );


            if (!ValidationUtility.isValidName(
                    location)) {

                System.out.println(
                        "Invalid location."
                );

                return;
            }


            double travelBudget =
                    InputUtility.readDouble(
                            "Enter Travel Budget: "
                    );


            if (!ValidationUtility.isValidAmount(
                    travelBudget)) {

                System.out.println(
                        "Travel budget must be greater than zero."
                );

                return;
            }


            Department department =
                    new Department(
                            departmentId,
                            departmentName,
                            location,
                            travelBudget,
                            true
                    );


            departmentService.addDepartment(
                    department
            );


            System.out.println(
                    "Department added successfully."
            );

            System.out.println(
                    department
            );


        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // VIEW DEPARTMENTS
    // =========================================================

    private void viewDepartments() {

        Collection<Department> departments =
                departmentService.getAllDepartments();

        if (departments == null ||
                departments.isEmpty()) {

            System.out.println(
                    "\nNo departments available."
            );

            return;
        }

        List<Department> departmentList =
                departments.stream().toList();

        int pageSize =
                InputUtility.readInt(
                        "Enter page size: "
                );

        if (pageSize <= 0) {

            System.out.println(
                    "Page size must be greater than zero."
            );

            return;
        }

        int totalPages =
                PaginationUtility.getTotalPages(
                        departmentList.size(),
                        pageSize
                );

        int currentPage = 1;

        while (true) {

            List<Department> page =
                    PaginationUtility.getPage(
                            departmentList,
                            currentPage,
                            pageSize
                    );

            List<String[]> rows =
                    page.stream()
                            .map(department ->
                                    new String[]{
                                            department.getDepartmentId(),
                                            department.getDepartmentName(),
                                            department.getLocation(),
                                            String.valueOf(
                                                    department.getTravelBudget()),
                                            String.valueOf(
                                                    department.isActive())
                                    })
                            .toList();

            TablePrinter.printTable(
                    "DEPARTMENTS",
                    new String[]{
                            "ID",
                            "NAME",
                            "LOCATION",
                            "BUDGET",
                            "ACTIVE"
                    },
                    rows
            );

            TablePrinter.printPageInfo(
                    currentPage,
                    totalPages
            );

            System.out.println();
            System.out.println("1. Next Page");
            System.out.println("2. Previous Page");
            System.out.println("0. Back");

            int choice =
                    InputUtility.readInt(
                            "Enter choice: "
                    );

            if (choice == 1) {

                if (currentPage < totalPages) {

                    currentPage++;

                } else {

                    System.out.println(
                            "Already on the last page."
                    );
                }

            } else if (choice == 2) {

                if (currentPage > 1) {

                    currentPage--;

                } else {

                    System.out.println(
                            "Already on the first page."
                    );
                }

            } else if (choice == 0) {

                break;

            } else {

                System.out.println(
                        "Invalid choice."
                );
            }
        }
    }


    // =========================================================
    // REGISTER MANAGER
    // =========================================================

    private void registerManager() {

        try {

            // -------------------------------------------------
            // AUTO GENERATED MANAGER ID
            // -------------------------------------------------

            String managerId =
                    IdGenerator.generateManagerId();

            System.out.println(
                    "Generated Manager ID : "
                            + managerId
            );


            // -------------------------------------------------
            // USERNAME
            // -------------------------------------------------

            String username =
                    InputUtility.readString(
                            "Enter Username: "
                    );


            if (!ValidationUtility.isValidUsername(
                    username)) {

                System.out.println(
                        "Invalid username."
                );

                return;
            }


            // -------------------------------------------------
            // PASSWORD
            // -------------------------------------------------

            String password =
                    InputUtility.readString(
                            "Enter Password (password should be:>8 chars,uppercase,lowercase,digit,special char) : "
                    );


            if (!ValidationUtility.isValidPassword(
                    password)) {

                System.out.println(
                        "Password must contain at least 8 characters, "
                                + "uppercase, lowercase, digit "
                                + "and special character."
                );

                return;
            }


            // -------------------------------------------------
            // NAME
            // -------------------------------------------------

            String name =
                    InputUtility.readString(
                            "Enter Manager Name: "
                    );


            if (!ValidationUtility.isValidName(
                    name)) {

                System.out.println(
                        "Invalid manager name."
                );

                return;
            }


            // -------------------------------------------------
            // EMAIL
            // -------------------------------------------------

            String email =
                    InputUtility.readString(
                            "Enter Email: "
                    ).toLowerCase();


            if (!ValidationUtility.isValidEmail(
                    email)) {

                System.out.println(
                        "Invalid email."
                );

                return;
            }


            // -------------------------------------------------
            // MOBILE
            // -------------------------------------------------

            String mobileNumber =
                    InputUtility.readString(
                            "Enter Mobile Number: "
                    );


            if (!ValidationUtility.isValidMobile(
                    mobileNumber)) {

                System.out.println(
                        "Invalid mobile number."
                );

                return;
            }


            // -------------------------------------------------
            // DESIGNATION
            // -------------------------------------------------

            String designation =
                    InputUtility.readString(
                            "Enter Designation: "
                    );


            if (!ValidationUtility.isValidName(
                    designation)) {

                System.out.println(
                        "Invalid designation."
                );

                return;
            }


            // -------------------------------------------------
            // DEPARTMENT
            // -------------------------------------------------

            String departmentId =
                    InputUtility.readString(
                            "Enter Department ID: "
                    ).toUpperCase();


            if (!ValidationUtility.isValidId(
                    departmentId)) {

                System.out.println(
                        "Invalid Department ID."
                );

                return;
            }


            Department department =
                    departmentService
                            .searchDepartmentById(
                                    departmentId
                            )
                            .orElse(null);


            if (department == null) {

                System.out.println(
                        "Department not found."
                );

                return;
            }


            // -------------------------------------------------
            // CREATE MANAGER
            // -------------------------------------------------
            /*
             * Manager constructor does NOT accept Role.
             *
             * Manager itself sets:
             *
             * setRole(Role.MANAGER)
             *
             * Also managerId = null because
             * manager is not assigned under another manager.
             */

            Manager manager =
                    new Manager(
                            managerId,
                            username,
                            password,
                            name,
                            email,
                            mobileNumber,
                            designation,
                            null,
                            department,
                            true
                    );


            employeeService.registerManager(
                    manager
            );


            System.out.println(
                    "Manager registered successfully."
            );

            System.out.println(
                    manager
            );


        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // REGISTER EMPLOYEE
    // =========================================================

    private void registerEmployee() {

        try {

            // -------------------------------------------------
            // AUTO GENERATED EMPLOYEE ID
            // -------------------------------------------------

            String employeeId =
                    IdGenerator.generateEmployeeId();

            System.out.println(
                    "Generated Employee ID : "
                            + employeeId
            );


            // -------------------------------------------------
            // USERNAME
            // -------------------------------------------------

            String username =
                    InputUtility.readString(
                            "Enter Username: "
                    );


            if (!ValidationUtility.isValidUsername(
                    username)) {

                System.out.println(
                        "Invalid username."
                );

                return;
            }


            // -------------------------------------------------
            // PASSWORD
            // -------------------------------------------------

            String password =
                    InputUtility.readString(
                            "Enter Password: "
                    );


            if (!ValidationUtility.isValidPassword(
                    password)) {

                System.out.println(
                        "Password must contain at least 8 characters, "
                                + "uppercase, lowercase, digit "
                                + "and special character."
                );

                return;
            }


            // -------------------------------------------------
            // NAME
            // -------------------------------------------------

            String name =
                    InputUtility.readString(
                            "Enter Employee Name: "
                    );


            if (!ValidationUtility.isValidName(
                    name)) {

                System.out.println(
                        "Invalid employee name."
                );

                return;
            }


            // -------------------------------------------------
            // EMAIL
            // -------------------------------------------------

            String email =
                    InputUtility.readString(
                            "Enter Email: "
                    ).toLowerCase();


            if (!ValidationUtility.isValidEmail(
                    email)) {

                System.out.println(
                        "Invalid email."
                );

                return;
            }


            // -------------------------------------------------
            // MOBILE
            // -------------------------------------------------

            String mobileNumber =
                    InputUtility.readString(
                            "Enter Mobile Number: "
                    );


            if (!ValidationUtility.isValidMobile(
                    mobileNumber)) {

                System.out.println(
                        "Invalid mobile number."
                );

                return;
            }


            // -------------------------------------------------
            // DESIGNATION
            // -------------------------------------------------

            String designation =
                    InputUtility.readString(
                            "Enter Designation: "
                    );


            if (!ValidationUtility.isValidName(
                    designation)) {

                System.out.println(
                        "Invalid designation."
                );

                return;
            }


            // -------------------------------------------------
            // MANAGER
            // -------------------------------------------------

            String managerId =
                    InputUtility.readString(
                            "Enter Manager ID: "
                    ).toUpperCase();


            if (!ValidationUtility.isValidId(
                    managerId)) {

                System.out.println(
                        "Invalid Manager ID."
                );

                return;
            }


            Employee manager =
                    employeeService
                            .searchEmployeeById(
                                    managerId
                            )
                            .orElse(null);


            if (manager == null) {

                System.out.println(
                        "Manager not found."
                );

                return;
            }


            // -------------------------------------------------
            // VERIFY SELECTED USER IS MANAGER
            // -------------------------------------------------

            if (manager.getRole() == null ||
                    !manager.getRole().name()
                            .equals("MANAGER")) {

                System.out.println(
                        "Selected user is not a manager."
                );

                return;
            }


            // -------------------------------------------------
            // DEPARTMENT
            // -------------------------------------------------

            String departmentId =
                    InputUtility.readString(
                            "Enter Department ID: "
                    ).toUpperCase();


            if (!ValidationUtility.isValidId(
                    departmentId)) {

                System.out.println(
                        "Invalid Department ID."
                );

                return;
            }


            Department department =
                    departmentService
                            .searchDepartmentById(
                                    departmentId
                            )
                            .orElse(null);


            if (department == null) {

                System.out.println(
                        "Department not found."
                );

                return;
            }


            // -------------------------------------------------
            // CREATE EMPLOYEE
            // -------------------------------------------------

            Employee employee =
                    new Employee(
                            employeeId,
                            username,
                            password,
                            name,
                            email,
                            mobileNumber,
                            designation,
                            managerId,
                            department,
                            true
                    );


            employeeService.registerEmployee(
                    employee
            );


            System.out.println(
                    "Employee registered successfully."
            );

            System.out.println(
                    employee
            );


        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // SEARCH EMPLOYEE
    // =========================================================

    private void searchEmployee() {

        String employeeId =
                InputUtility.readString(
                        "Enter Employee ID: "
                ).toUpperCase();


        employeeService
                .searchEmployeeById(employeeId)
                .ifPresentOrElse(

                        System.out::println,

                        () -> System.out.println(
                                "Employee not found."
                        )
                );
    }


    // =========================================================
    // VIEW ALL EMPLOYEES
    // =========================================================

//    private void viewAllEmployees() {
//
//        Collection<Employee> employees =
//                employeeService.getAllEmployees();
//
//        if (employees == null ||
//                employees.isEmpty()) {
//
//            System.out.println(
//                    "\nNo employees available."
//            );
//
//            return;
//        }
//
//        List<Employee> employeeList =
//                employees.stream().toList();
//
//        int pageSize =
//                InputUtility.readInt(
//                        "Enter page size: "
//                );
//
//        if (pageSize <= 0) {
//
//            System.out.println(
//                    "Page size must be greater than zero."
//            );
//
//            return;
//        }
//
//        int totalPages =
//                PaginationUtility.getTotalPages(
//                        employeeList.size(),
//                        pageSize
//                );
//
//        int currentPage = 1;
//
//        while (true) {
//
//            List<Employee> page =
//                    PaginationUtility.getPage(
//                            employeeList,
//                            currentPage,
//                            pageSize
//                    );
//
//            List<String[]> rows =
//                    page.stream()
//                            .map(employee ->
//                                    new String[]{
//                                            employee.getUserId(),
//                                            employee.getName(),
//                                            employee.getEmail(),
//                                            employee.getMobileNumber(),
//                                            employee.getDesignation(),
//                                            employee.getRole() != null
//                                                    ? employee.getRole().name()
//                                                    : "",
//                                            employee.getManagerId() != null
//                                                    ? employee.getManagerId()
//                                                    : "",
//                                            employee.getDepartment() != null
//                                                    ? employee.getDepartment()
//                                                    .getDepartmentName()
//                                                    : "",
//                                            employee.isActive()
//                                                    ? "ACTIVE"
//                                                    : "INACTIVE"
//                                    })
//                            .toList();
//
//            TablePrinter.printTable(
//                    "EMPLOYEES",
//                    new String[]{
//                            "ID",
//                            "NAME",
//                            "EMAIL",
//                            "MOBILE",
//                            "DESIGNATION",
//                            "ROLE",
//                            "MANAGER",
//                            "DEPARTMENT",
//                            "STATUS"
//                    },
//                    rows
//            );
//
//            TablePrinter.printPageInfo(
//                    currentPage,
//                    totalPages
//            );
//
//            System.out.println();
//            System.out.println("1. Next Page");
//            System.out.println("2. Previous Page");
//            System.out.println("0. Back");
//
//            int choice =
//                    InputUtility.readInt(
//                            "Enter choice: "
//                    );
//
//            if (choice == 1) {
//
//                if (currentPage < totalPages) {
//
//                    currentPage++;
//
//                } else {
//
//                    System.out.println(
//                            "Already on the last page."
//                    );
//                }
//
//            } else if (choice == 2) {
//
//                if (currentPage > 1) {
//
//                    currentPage--;
//
//                } else {
//
//                    System.out.println(
//                            "Already on the first page."
//                    );
//                }
//
//            } else if (choice == 0) {
//
//                break;
//
//            } else {
//
//                System.out.println(
//                        "Invalid choice."
//                );
//            }
//        }
//    }


    // =========================================================
    // UPDATE EMPLOYEE CONTACT
    // =========================================================

    private void updateEmployeeContact() {

        try {

            String employeeId =
                    InputUtility.readString(
                            "Enter Employee ID: "
                    ).toUpperCase();


            Employee employee =
                    employeeService
                            .searchEmployeeById(
                                    employeeId
                            )
                            .orElse(null);


            if (employee == null) {

                System.out.println(
                        "Employee not found."
                );

                return;
            }


            String email =
                    InputUtility.readString(
                            "Enter New Email: "
                    ).toLowerCase();


            if (!ValidationUtility.isValidEmail(
                    email)) {

                System.out.println(
                        "Invalid email."
                );

                return;
            }


            String mobile =
                    InputUtility.readString(
                            "Enter New Mobile Number: "
                    );


            if (!ValidationUtility.isValidMobile(
                    mobile)) {

                System.out.println(
                        "Invalid mobile number."
                );

                return;
            }


            employee.setEmail(email);
            employee.setMobileNumber(mobile);


            employeeService.updateEmployee(
                    employee
            );


            System.out.println(
                    "Employee updated successfully."
            );


        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // DELETE EMPLOYEE
    // =========================================================

    private void deleteEmployee() {

        try {

            String employeeId =
                    InputUtility.readString(
                            "Enter Employee ID: "
                    ).toUpperCase();


            employeeService.deleteEmployee(
                    employeeId
            );


            System.out.println(
                    "Employee deactivated successfully."
            );


        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }
}