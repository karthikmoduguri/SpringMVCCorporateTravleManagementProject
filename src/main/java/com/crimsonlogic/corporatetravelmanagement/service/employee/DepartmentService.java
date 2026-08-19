package com.crimsonlogic.corporatetravelmanagement.service.employee;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.mapper.DepartmentMapper;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Department;

import java.util.Collection;
import java.util.Optional;

public class DepartmentService implements IDepartmentService {

    private final DepartmentMapper departmentMapper;

    public DepartmentService(
            DepartmentMapper departmentMapper) {

        this.departmentMapper = departmentMapper;
    }

    // =============================
    // ADD DEPARTMENT
    // =============================

    @Override
    public void addDepartment(Department department)
            throws InvalidDataException {

        if (department == null ||
                department.getDepartmentId() == null) {

            throw new InvalidDataException(
                    "Department details cannot be null."
            );
        }

        if (departmentMapper.getDepartmentById(
                department.getDepartmentId()) != null) {

            throw new InvalidDataException(
                    "Department already exists."
            );
        }

        departmentMapper.addDepartment(department);
    }


    // =============================
    // SEARCH DEPARTMENT
    // =============================

    @Override
    public Optional<Department> searchDepartmentById(
            String departmentId) {

        if (departmentId == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(
                departmentMapper.getDepartmentById(
                        departmentId.toUpperCase()
                )
        );
    }


    // =============================
    // VIEW ALL DEPARTMENTS
    // =============================

    @Override
    public Collection<Department> getAllDepartments() {

        return departmentMapper.getAllDepartments();
    }


    // =============================
    // UPDATE DEPARTMENT
    // =============================

    @Override
    public void updateDepartment(
            Department department)
            throws InvalidDataException {

        if (department == null ||
                department.getDepartmentId() == null) {

            throw new InvalidDataException(
                    "Department details cannot be null."
            );
        }

        if (departmentMapper.getDepartmentById(
                department.getDepartmentId()) == null) {

            throw new InvalidDataException(
                    "Department not found."
            );
        }

        departmentMapper.updateDepartment(department);
    }


    // =============================
    // DEACTIVATE DEPARTMENT
    // =============================

    @Override
    public void deactivateDepartment(
            String departmentId)
            throws InvalidDataException {

        if (departmentId == null) {

            throw new InvalidDataException(
                    "Department ID cannot be null."
            );
        }

        if (departmentMapper.getDepartmentById(
                departmentId) == null) {

            throw new InvalidDataException(
                    "Department not found."
            );
        }

        departmentMapper.deactivateDepartment(
                departmentId
        );
    }
}