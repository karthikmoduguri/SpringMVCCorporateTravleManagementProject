package com.crimsonlogic.corporatetravelmanagement.controller.authentication;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.service.authentication.IAuthenticationService;

import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/auth")
public class LoginController {

    private final IAuthenticationService authenticationService;

    public LoginController(
            IAuthenticationService authenticationService) {

        this.authenticationService =
                authenticationService;
    }

    // ========================================
    // LOGIN PAGE
    // ========================================

    @GetMapping("/login")
    public String loginForm() {

        return "login";
    }

    // ========================================
    // LOGIN
    // ========================================

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        LoginUser loginUser =
                authenticationService.login(
                        username,
                        password
                );

        if (loginUser == null) {

            model.addAttribute(
                    "error",
                    "Invalid username or password."
            );

            return "login";
        }

        WebSessionManager.login(
                session,
                loginUser
        );

        return "redirect:/home";
    }

    // ========================================
    // LOGOUT
    // ========================================

    @GetMapping("/logout")
    public String logout(
            HttpSession session) {

        WebSessionManager.logout(session);
        return "redirect:/auth/login";
    }
}