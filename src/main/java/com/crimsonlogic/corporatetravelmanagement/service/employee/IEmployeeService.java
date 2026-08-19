package com.crimsonlogic.corporatetravelmanagement.service.employee;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.employee.DuplicateEmployeeException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.employee.EmployeeNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Manager;

import javax.servlet.http.HttpSession;
import java.util.Collection;
import java.util.Optional;

public interface IEmployeeService {

    // ========================================
    // EMPLOYEE
    // ========================================

    void registerEmployee(Employee employee)
            throws DuplicateEmployeeException;

    Optional<Employee> searchEmployeeById(
            String employeeId);

    Collection<Employee> getAllEmployees(
            HttpSession session);

    void updateEmployee(Employee employee)
            throws EmployeeNotFoundException;

    void deleteEmployee(String employeeId)
            throws EmployeeNotFoundException;

    boolean employeeExists(String employeeId);


    // ========================================
    // MANAGER
    // ========================================

    void registerManager(Manager manager)
            throws DuplicateEmployeeException;
}