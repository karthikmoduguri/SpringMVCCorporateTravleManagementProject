package com.crimsonlogic.corporatetravelmanagement.mapper;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Department;

import java.util.List;

public interface DepartmentMapper {

    int addDepartment(Department department);

    Department getDepartmentById(String departmentId);

    List<Department> getAllDepartments();

    int updateDepartment(Department department);

    int deactivateDepartment(String departmentId);

}
