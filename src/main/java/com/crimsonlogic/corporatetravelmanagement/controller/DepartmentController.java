package com.crimsonlogic.corporatetravelmanagement.controller;

import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Department;
import com.crimsonlogic.corporatetravelmanagement.service.employee.IDepartmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Optional;

@Controller
@RequestMapping("/department")
public class DepartmentController {

    private final IDepartmentService departmentService;

    public DepartmentController(
            IDepartmentService departmentService) {

        this.departmentService = departmentService;
    }

    @GetMapping("/list")
    public String list(Model model) {

        model.addAttribute(
                "departments",
                departmentService.getAllDepartments()
        );

        return "department-list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {

        model.addAttribute(
                "department",
                new Department()
        );

        return "department-add";
    }

    @PostMapping("/add")
    public String add(
            @ModelAttribute Department department)
            throws InvalidDataException {

        departmentService.addDepartment(department);

        return "redirect:/department/list";
    }

    @GetMapping("/search")
    public String search(
            @RequestParam String departmentId,
            Model model) {

        model.addAttribute(
                "department",
                departmentService
                        .searchDepartmentById(departmentId)
                        .orElse(null)
        );

        return "department-search";
    }

    @GetMapping("/edit/{departmentId}")
    public String editForm(
            @PathVariable String departmentId,
            Model model) {

        model.addAttribute(
                "department",
                departmentService
                        .searchDepartmentById(departmentId)
                        .orElse(null)
        );

        return "department-edit";
    }

    @PostMapping("/update")
    public String update(
            @ModelAttribute Department department)
            throws InvalidDataException {

        departmentService.updateDepartment(department);

        return "redirect:/department/list";
    }

    @PostMapping("/delete/{departmentId}")
    public String delete(
            @PathVariable String departmentId)
            throws InvalidDataException {

        departmentService.deactivateDepartment(
                departmentId
        );

        return "redirect:/department/list";
    }
}