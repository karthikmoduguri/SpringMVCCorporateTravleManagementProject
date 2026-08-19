package com.crimsonlogic.corporatetravelmanagement.service.employee;

import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.employee.DuplicateEmployeeException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.employee.EmployeeNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.mapper.UserMapper;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.SessionManager;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Department;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Manager;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.PasswordUtility;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;
import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import javax.servlet.http.HttpSession;
import java.util.*;

public class EmployeeService implements IEmployeeService{

    private final UserMapper userMapper;
    private final DepartmentService departmentService;
    public EmployeeService(
            UserMapper userMapper,
            DepartmentService departmentService) {

        this.userMapper = userMapper;
        this.departmentService = departmentService;
    }


    // create a employee
    @Override
    public void registerEmployee(
            Employee employee)
            throws DuplicateEmployeeException {

        if (employee == null) {
            throw new IllegalArgumentException(
                    "Employee details cannot be null."
            );
        }

        // ========================================
        // GENERATE EMPLOYEE ID
        // ========================================

        if (employee.getUserId() == null) {

            employee.setUserId(
                    IdGenerator.generateEmployeeId()
            );
        }

        // ========================================
        // VALIDATE ID
        // ========================================

        if (!ValidationUtility.isValidId(
                employee.getUserId())) {

            throw new IllegalArgumentException(
                    "Invalid employee ID."
            );
        }

        // ========================================
        // USERNAME
        // ========================================

        if (!ValidationUtility.isValidUsername(
                employee.getUsername())) {

            throw new IllegalArgumentException(
                    "Invalid username."
            );
        }

        // ========================================
        // PASSWORD
        // ========================================

        if (!ValidationUtility.isValidPassword(
                employee.getPassword())) {

            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters, " +
                            "uppercase, lowercase, digit and special character."
            );
        }

        // ========================================
        // NAME
        // ========================================

        if (!ValidationUtility.isValidName(
                employee.getName())) {

            throw new IllegalArgumentException(
                    "Invalid employee name."
            );
        }

        // ========================================
        // EMAIL
        // ========================================

        if (!ValidationUtility.isValidEmail(
                employee.getEmail())) {

            throw new IllegalArgumentException(
                    "Invalid email."
            );
        }

        // ========================================
        // MOBILE
        // ========================================

        if (!ValidationUtility.isValidMobile(
                employee.getMobileNumber())) {

            throw new IllegalArgumentException(
                    "Invalid mobile number."
            );
        }

        // ========================================
        // DESIGNATION
        // ========================================

        if (!ValidationUtility.isValidName(
                employee.getDesignation())) {

            throw new IllegalArgumentException(
                    "Invalid designation."
            );
        }

        // ========================================
        // MANAGER
        // ========================================

        String managerId =
                employee.getManagerId();

        if (managerId == null) {

            throw new IllegalArgumentException(
                    "Manager ID is required."
            );
        }

        managerId = managerId.toUpperCase();

        if (!ValidationUtility.isValidId(managerId)) {

            throw new IllegalArgumentException(
                    "Invalid manager ID."
            );
        }

        Employee manager =
                userMapper.getEmployeeById(managerId);

        if (manager == null) {

            throw new IllegalArgumentException(
                    "Manager not found."
            );
        }

        if (manager.getRole() == null ||
                !manager.getRole().name()
                        .equals("MANAGER")) {

            throw new IllegalArgumentException(
                    "Selected user is not a manager."
            );
        }

        employee.setManagerId(managerId);

        // ========================================
        // DEPARTMENT
        // ========================================

        Department department =
                employee.getDepartment();

        if (department == null ||
                department.getDepartmentId() == null) {

            throw new IllegalArgumentException(
                    "Department is required."
            );
        }

        String departmentId =
                department.getDepartmentId()
                        .toUpperCase();

        if (!ValidationUtility.isValidId(
                departmentId)) {

            throw new IllegalArgumentException(
                    "Invalid department ID."
            );
        }

        Department existingDepartment =
                departmentService
                        .searchDepartmentById(
                                departmentId
                        )
                        .orElse(null);

        if (existingDepartment == null) {

            throw new IllegalArgumentException(
                    "Department not found."
            );
        }

        employee.setDepartment(existingDepartment);

        // ========================================
        // DUPLICATE CHECK
        // ========================================

        if (userMapper.getEmployeeById(
                employee.getUserId()) != null) {

            throw new DuplicateEmployeeException(
                    "Employee already exists."
            );
        }

        // ========================================
        // PASSWORD HASH
        // ========================================

        employee.setPassword(
                PasswordUtility.hashPassword(
                        employee.getPassword()
                )
        );

        // ========================================
        // SAVE
        // ========================================

        userMapper.insertEmployee(employee);
    }


    // search using optional
    @Override
    public Optional<Employee> searchEmployeeById(
            String employeeId) {

        if (employeeId == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(
                userMapper.getEmployeeById(
                        employeeId.toUpperCase()
                )
        );
    }


    // update employee
    @Override
    public void updateEmployee(
            Employee employee)
            throws EmployeeNotFoundException {

        if (employee == null ||
                employee.getUserId() == null) {

            throw new IllegalArgumentException(
                    "Employee details cannot be null."
            );
        }

        Employee existing =
                userMapper.getEmployeeById(
                        employee.getUserId()
                );

        if (existing == null) {

            throw new EmployeeNotFoundException(
                    "Employee not found."
            );
        }

        if (!ValidationUtility.isValidEmail(
                employee.getEmail())) {

            throw new IllegalArgumentException(
                    "Invalid email."
            );
        }

        if (!ValidationUtility.isValidMobile(
                employee.getMobileNumber())) {

            throw new IllegalArgumentException(
                    "Invalid mobile number."
            );
        }

        userMapper.updateEmployee(employee);
    }


    // delete employee
    @Override
    public void deleteEmployee(
            String employeeId)
            throws EmployeeNotFoundException {

        if (employeeId == null) {

            throw new IllegalArgumentException(
                    "Employee ID cannot be null."
            );
        }

        Employee employee =
                userMapper.getEmployeeById(
                        employeeId.toUpperCase()
                );

        if (employee == null) {

            throw new EmployeeNotFoundException(
                    "Employee not found."
            );
        }

        userMapper.deactivateEmployee(
                employeeId.toUpperCase()
        );
    }


    // view employees all
    @Override
    public Collection<Employee> getAllEmployees(
            HttpSession session) {

        LoginUser currentUser =
                WebSessionManager.getCurrentUser(
                        session
                );

        if (currentUser == null) {
            return List.of();
        }

        // ========================================
        // ADMIN
        // ========================================

        if (currentUser.getRole() == Role.ADMIN) {

            return userMapper.getAllEmployees();
        }

        // ========================================
        // MANAGER
        // ========================================

        if (currentUser.getRole() == Role.MANAGER) {

            List<String> employeeIds =
                    userMapper.getEmployeesByManager(
                            currentUser.getUserId()
                    );

            return employeeIds.stream()
                    .map(userMapper::getEmployeeById)
                    .filter(Objects::nonNull)
                    .toList();
        }

        // ========================================
        // EMPLOYEE
        // ========================================

        Employee employee =
                userMapper.getEmployeeById(
                        currentUser.getUserId()
                );

        return employee == null
                ? List.of()
                : List.of(employee);
    }

    @Override
    public boolean employeeExists(
            String employeeId) {

        if (employeeId == null) {
            return false;
        }

        return userMapper.getEmployeeById(
                employeeId.toUpperCase()
        ) != null;
    }


    @Override
    public void registerManager(
            Manager manager)
            throws DuplicateEmployeeException {

        if (manager == null) {
            throw new IllegalArgumentException(
                    "Manager details cannot be null."
            );
        }

        // ========================================
        // GENERATE MANAGER ID
        // ========================================

        if (manager.getUserId() == null) {

            manager.setUserId(
                    IdGenerator.generateManagerId()
            );
        }

        // ========================================
        // VALIDATE ID
        // ========================================

        if (!ValidationUtility.isValidId(
                manager.getUserId())) {

            throw new IllegalArgumentException(
                    "Invalid manager ID."
            );
        }

        // ========================================
        // USERNAME
        // ========================================

        if (!ValidationUtility.isValidUsername(
                manager.getUsername())) {

            throw new IllegalArgumentException(
                    "Invalid username."
            );
        }

        // ========================================
        // PASSWORD
        // ========================================

        if (!ValidationUtility.isValidPassword(
                manager.getPassword())) {

            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters, " +
                            "uppercase, lowercase, digit and special character."
            );
        }

        // ========================================
        // NAME
        // ========================================

        if (!ValidationUtility.isValidName(
                manager.getName())) {

            throw new IllegalArgumentException(
                    "Invalid manager name."
            );
        }

        // ========================================
        // EMAIL
        // ========================================

        if (!ValidationUtility.isValidEmail(
                manager.getEmail())) {

            throw new IllegalArgumentException(
                    "Invalid email."
            );
        }

        // ========================================
        // MOBILE
        // ========================================

        if (!ValidationUtility.isValidMobile(
                manager.getMobileNumber())) {

            throw new IllegalArgumentException(
                    "Invalid mobile number."
            );
        }

        // ========================================
        // DESIGNATION
        // ========================================

        if (!ValidationUtility.isValidName(
                manager.getDesignation())) {

            throw new IllegalArgumentException(
                    "Invalid designation."
            );
        }

        // ========================================
        // DEPARTMENT
        // ========================================

        Department department =
                manager.getDepartment();

        if (department == null ||
                department.getDepartmentId() == null) {

            throw new IllegalArgumentException(
                    "Department is required."
            );
        }

        String departmentId =
                department.getDepartmentId()
                        .toUpperCase();

        if (!ValidationUtility.isValidId(
                departmentId)) {

            throw new IllegalArgumentException(
                    "Invalid department ID."
            );
        }

        Department existingDepartment =
                departmentService
                        .searchDepartmentById(departmentId)
                        .orElse(null);

        if (existingDepartment == null) {

            throw new IllegalArgumentException(
                    "Department not found."
            );
        }

        manager.setDepartment(existingDepartment);

        // ========================================
        // DUPLICATE CHECK
        // ========================================

        if (userMapper.getEmployeeById(
                manager.getUserId()) != null) {

            throw new DuplicateEmployeeException(
                    "Manager already exists."
            );
        }

        // ========================================
        // PASSWORD HASH
        // ========================================

        manager.setPassword(
                PasswordUtility.hashPassword(
                        manager.getPassword()
                )
        );

        // ========================================
        // SAVE
        // ========================================

        userMapper.insertManager(manager);
    }



}