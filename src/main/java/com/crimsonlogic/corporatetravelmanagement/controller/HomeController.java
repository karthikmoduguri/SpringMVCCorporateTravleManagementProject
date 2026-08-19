package com.crimsonlogic.corporatetravelmanagement.controller;

import com.crimsonlogic.corporatetravelmanagement.authorization.RequireRole;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home() {

        return "home";
    }


    @GetMapping("/admin-test")
    @RequireRole(Role.ADMIN)
    public String adminTest() {

        return "admin-test";
    }
}