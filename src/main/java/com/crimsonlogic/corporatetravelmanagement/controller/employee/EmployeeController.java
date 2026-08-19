package com.crimsonlogic.corporatetravelmanagement.controller.employee;

import com.crimsonlogic.corporatetravelmanagement.authorization.RequireRole;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.employee.DuplicateEmployeeException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.employee.EmployeeNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Manager;
import com.crimsonlogic.corporatetravelmanagement.service.employee.IEmployeeService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    private final IEmployeeService employeeService;

    public EmployeeController(
            IEmployeeService employeeService) {

        this.employeeService = employeeService;
    }

    // =========================================================
    // LIST
    // =========================================================

    @GetMapping("/list")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String list(
            HttpSession session,
            Model model) {

        model.addAttribute(
                "employees",
                employeeService.getAllEmployees(session)
        );

        return "employee/list";
    }

    // =========================================================
    // ADD EMPLOYEE
    // =========================================================

    @GetMapping("/add")
    @RequireRole(Role.ADMIN)
    public String addForm(Model model) {

        model.addAttribute(
                "employee",
                new Employee()
        );

        return "employee/add";
    }

    @PostMapping("/add")
    @RequireRole(Role.ADMIN)
    public String add(
            @ModelAttribute Employee employee) throws DuplicateEmployeeException {

        employeeService.registerEmployee(
                employee
        );

        return "redirect:/employee/list";
    }

    // =========================================================
    // SEARCH
    // =========================================================

    @GetMapping("/search")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER
    })
    public String searchForm() {

        return "employee/search";
    }

    @GetMapping("/search/result")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER
    })
    public String search(
            @RequestParam String employeeId,
            Model model) {

        model.addAttribute(
                "employee",
                employeeService
                        .searchEmployeeById(employeeId)
                        .orElse(null)
        );

        return "employee/search";
    }

    // =========================================================
    // EDIT
    // =========================================================

    @GetMapping("/edit/{employeeId}")
    @RequireRole(Role.ADMIN)
    public String editForm(
            @PathVariable String employeeId,
            Model model) {

        model.addAttribute(
                "employee",
                employeeService
                        .searchEmployeeById(employeeId)
                        .orElse(null)
        );

        return "employee/edit";
    }

    @PostMapping("/update")
    @RequireRole(Role.ADMIN)
    public String update(
            @ModelAttribute Employee employee) throws EmployeeNotFoundException {

        employeeService.updateEmployee(
                employee
        );

        return "redirect:/employee/list";
    }

    // =========================================================
    // DELETE / DEACTIVATE
    // =========================================================

    @PostMapping("/delete/{employeeId}")
    @RequireRole(Role.ADMIN)
    public String delete(
            @PathVariable String employeeId) throws EmployeeNotFoundException {

        employeeService.deleteEmployee(
                employeeId
        );

        return "redirect:/employee/list";
    }

    // =========================================================
    // ADD MANAGER
    // =========================================================

    @GetMapping("/manager/add")
    @RequireRole(Role.ADMIN)
    public String managerForm(
            Model model) {

        model.addAttribute(
                "manager",
                new Manager()
        );

        return "employee/manager-add";
    }

    @PostMapping("/manager/add")
    @RequireRole(Role.ADMIN)
    public String addManager(
            @ModelAttribute Manager manager) throws DuplicateEmployeeException {

        employeeService.registerManager(
                manager
        );

        return "redirect:/employee/list";
    }
}