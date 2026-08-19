package com.crimsonlogic.corporatetravelmanagement.mapper;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Admin;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Manager;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {

    int insertEmployee(Employee employee);

    int insertManager(Manager manager);

    int insertAdmin(Admin admin);

    LoginUser findByUsername(String username);

    Employee getEmployeeById(String employeeId);

    List<Employee> getAllEmployees();

    List<String> getEmployeesByManager(
            String managerId);

    int updateEmployee(Employee employee);

    int deactivateEmployee(String employeeId);
}