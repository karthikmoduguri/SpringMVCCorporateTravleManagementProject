package com.crimsonlogic.corporatetravelmanagement.service.employee;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Department;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class DepartmentService {

    private final Map<String, Department> departments =
            new HashMap<>();


    // create department
    public void addDepartment(Department department) throws InvalidDataException {

        if (department == null || department.getDepartmentId() == null) {

            throw new InvalidDataException(
                    "Department details cannot be null"
            );
        }

        String departmentId = department.getDepartmentId().toUpperCase();

        department.setDepartmentId(departmentId);

        if (departments.containsKey(departmentId)) {

            throw new InvalidDataException(
                    "Department already exists with ID: " + departmentId
            );
        }

        departments.put(departmentId, department);
    }


    // search using optional
    public Optional<Department> searchDepartmentById(String departmentId) {
        if (departmentId == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(
                departments.get(departmentId.toUpperCase())
        );
    }


    // view all depts....
    public Collection<Department> getAllDepartments() {
        return departments.values();
    }


    public boolean departmentExists(String departmentId) {

        return departmentId != null &&
                departments.containsKey(
                        departmentId.toUpperCase()
                );
    }


    public Map<String, Department> getDepartmentMap() {
        return departments;
    }
}