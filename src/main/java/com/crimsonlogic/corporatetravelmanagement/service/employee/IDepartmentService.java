package com.crimsonlogic.corporatetravelmanagement.service.employee;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Department;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface IDepartmentService {

    void addDepartment(Department department)
            throws InvalidDataException;

    Optional<Department> searchDepartmentById(
            String departmentId);

    Collection<Department> getAllDepartments();

    void updateDepartment(Department department)
            throws InvalidDataException;

    void deactivateDepartment(String departmentId)
            throws InvalidDataException;
}