package com.crimsonlogic.corporatetravelmanagement.utility.employee;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Department;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.service.employee.DepartmentService;
import com.crimsonlogic.corporatetravelmanagement.service.employee.EmployeeService;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import java.util.Optional;

public class EmployeeUtility {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;


    public EmployeeUtility(EmployeeService employeeService,
                           DepartmentService departmentService) {

        this.employeeService = employeeService;
        this.departmentService = departmentService;
    }


    // =========================================================
    // EMPLOYEE MENU
    // =========================================================

    public void employeeMenu() {

        int choice;

        do {

            System.out.println(
                    "\n========== EMPLOYEE MANAGEMENT =========="
            );

            System.out.println("1. Add Department");
            System.out.println("2. View Departments");
            System.out.println("3. Register Employee");
            System.out.println("4. Search Employee");
            System.out.println("5. View All Employees");
            System.out.println("6. Update Employee Contact");
            System.out.println("7. Delete Employee");
            System.out.println("0. Back");

            choice =
                    InputUtility.readInt(
                            "Enter choice: "
                    );

            switch (choice) {

                case 1 -> addDepartment();

                case 2 -> viewDepartments();

                case 3 -> registerEmployee();

                case 4 -> searchEmployee();

                case 5 -> viewAllEmployees();

                case 6 -> updateEmployeeContact();

                case 7 -> deleteEmployee();

                case 0 ->
                        System.out.println(
                                "Returning to Main Menu..."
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

    public void addDepartment() {

        try {

            String departmentId =
                    InputUtility.readString(
                            "Enter Department ID (Example: DEP001): "
                    ).toUpperCase();


            String departmentName =
                    InputUtility.readString(
                            "Enter Department Name (Example: Development): "
                    );


            String location =
                    InputUtility.readString(
                            "Enter Location (Example: Hyderabad): "
                    );


            double travelBudget =
                    InputUtility.readDouble(
                            "Enter Travel Budget (Example: 50000): "
                    );


            if (!ValidationUtility.isValidId(departmentId)) {

                System.out.println(
                        "Invalid Department ID. Example: DEP001"
                );

                return;
            }


            if (!ValidationUtility.isValidName(departmentName)) {

                System.out.println(
                        "Invalid department name."
                );

                return;
            }


            if (!ValidationUtility.isValidAmount(travelBudget)) {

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

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // VIEW DEPARTMENTS
    // =========================================================

    public void viewDepartments() {

        System.out.println(
                "\n--- DEPARTMENTS ---"
        );


        if (departmentService
                .getAllDepartments()
                .isEmpty()) {

            System.out.println(
                    "No departments available."
            );

            return;
        }


        departmentService
                .getAllDepartments()
                .forEach(System.out::println);
    }


    // =========================================================
    // REGISTER EMPLOYEE
    // =========================================================

    public void registerEmployee() {

        try {

            String employeeId =
                    InputUtility.readString(
                            "Enter Employee ID (Example: EMP001): "
                    ).toUpperCase();


            String employeeName =
                    InputUtility.readString(
                            "Enter Employee Name (Example: Karthik): "
                    );


            String email =
                    InputUtility.readString(
                            "Enter Email (Example: karthik@gmail.com): "
                    ).toLowerCase();


            String mobile =
                    InputUtility.readString(
                            "Enter Mobile Number (Example: 9876543210): "
                    );


            String designation =
                    InputUtility.readString(
                            "Enter Designation (Example: Developer): "
                    );


            String role =
                    InputUtility.readString(
                            "Enter Role (Example: Employee): "
                    );


            String managerId =
                    InputUtility.readString(
                            "Enter Manager ID (Example: EMP002 / NA): "
                    ).toUpperCase();


            String departmentId =
                    InputUtility.readString(
                            "Enter Department ID (Example: DEP001): "
                    ).toUpperCase();


            // =========================
            // VALIDATION
            // =========================

            if (!ValidationUtility.isValidId(employeeId)) {

                System.out.println(
                        "Invalid Employee ID. Example: EMP001"
                );

                return;
            }


            if (!ValidationUtility.isValidName(employeeName)) {

                System.out.println(
                        "Invalid employee name."
                );

                return;
            }


            if (!ValidationUtility.isValidEmail(email)) {

                System.out.println(
                        "Invalid email address."
                );

                return;
            }


            if (!ValidationUtility.isValidMobile(mobile)) {

                System.out.println(
                        "Invalid mobile number. Enter 10 digits."
                );

                return;
            }


            // =========================
            // OPTIONAL
            // =========================

            Optional<Department> optionalDepartment =
                    departmentService
                            .searchDepartmentById(
                                    departmentId
                            );


            if (optionalDepartment.isEmpty()) {

                System.out.println(
                        "Department not found."
                );

                return;
            }


            Department department =
                    optionalDepartment.get();


            if ("NA".equalsIgnoreCase(managerId)) {
                managerId = null;
            }


            Employee employee =
                    new Employee(
                            employeeId,
                            employeeName,
                            email,
                            mobile,
                            designation,
                            role,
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

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // SEARCH EMPLOYEE
    // =========================================================

    public void searchEmployee() {

        String employeeId =
                InputUtility.readString(
                        "Enter Employee ID (Example: EMP001): "
                ).toUpperCase();


        employeeService
                .searchEmployeeById(employeeId)
                .ifPresentOrElse(

                        System.out::println,

                        () ->
                                System.out.println(
                                        "Employee not found."
                                )
                );
    }


    // =========================================================
    // VIEW EMPLOYEES
    // =========================================================

    public void viewAllEmployees() {

        System.out.println(
                "\n--- EMPLOYEE LIST ---"
        );


        if (employeeService
                .getAllEmployees()
                .isEmpty()) {

            System.out.println(
                    "No employees available."
            );

            return;
        }


        employeeService
                .getAllEmployees()
                .forEach(System.out::println);
    }


    // =========================================================
    // UPDATE EMPLOYEE CONTACT
    // =========================================================

    public void updateEmployeeContact() {

        try {

            String employeeId =
                    InputUtility.readString(
                            "Enter Employee ID (Example: EMP001): "
                    ).toUpperCase();


            Optional<Employee> optionalEmployee =
                    employeeService
                            .searchEmployeeById(
                                    employeeId
                            );


            if (optionalEmployee.isEmpty()) {

                System.out.println(
                        "Employee not found."
                );

                return;
            }


            String email =
                    InputUtility.readString(
                            "Enter New Email (Example: user@gmail.com): "
                    ).toLowerCase();


            String mobile =
                    InputUtility.readString(
                            "Enter New Mobile Number (Example: 9876543210): "
                    );


            if (!ValidationUtility.isValidEmail(email)) {

                System.out.println(
                        "Invalid email address."
                );

                return;
            }


            if (!ValidationUtility.isValidMobile(mobile)) {

                System.out.println(
                        "Invalid mobile number."
                );

                return;
            }


            Employee employee =
                    optionalEmployee.get();


            employee.setEmail(email);
            employee.setMobileNumber(mobile);


            employeeService.updateEmployee(
                    employee
            );


            System.out.println(
                    "Employee contact updated successfully."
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

    public void deleteEmployee() {

        try {

            String employeeId =
                    InputUtility.readString(
                            "Enter Employee ID to delete (Example: EMP001): "
                    ).toUpperCase();


            employeeService.deleteEmployee(
                    employeeId
            );


            System.out.println(
                    "Employee deleted successfully."
            );

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }
}