package com.crimsonlogic.corporatetravelmanagement.service.employee;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.employee.DuplicateEmployeeException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.employee.EmployeeNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class EmployeeService {

    private final Map<String, Employee> employees = new HashMap<>();


    // create a employee
    public void registerEmployee(Employee employee)
            throws DuplicateEmployeeException {

        String employeeId = employee.getEmployeeId().toUpperCase();

        employee.setEmployeeId(employeeId);

        if (employees.containsKey(employeeId)) {
            throw new DuplicateEmployeeException(
                    "Employee already exists with ID: " + employeeId
            );
        }

        employees.put(employeeId, employee);
    }


    // search using optional
    public Optional<Employee> searchEmployeeById(String employeeId) {

        if (employeeId == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(
                employees.get(employeeId.toUpperCase())
        );
    }


    // update employee
    public void updateEmployee(Employee employee) throws EmployeeNotFoundException {

        String employeeId = employee.getEmployeeId().toUpperCase();

        if (!employees.containsKey(employeeId)) {

            throw new EmployeeNotFoundException(
                    "Employee not found with ID: " + employeeId
            );
        }
        employee.setEmployeeId(employeeId);
        employees.put(employeeId, employee);
    }


    // delete employee
    public void deleteEmployee(String employeeId) throws EmployeeNotFoundException {

        employeeId = employeeId.toUpperCase();

        if (!employees.containsKey(employeeId)) {

            throw new EmployeeNotFoundException(
                    "Employee not found with ID: " + employeeId
            );
        }
        employees.remove(employeeId);
    }


    // view employees all
    public Collection<Employee> getAllEmployees() {
        return employees.values();
    }


    public boolean employeeExists(String employeeId) {

        return employeeId != null &&
                employees.containsKey(employeeId.toUpperCase()
                );
    }


    public Map<String, Employee> getEmployeeMap() {
        return employees;
    }
}