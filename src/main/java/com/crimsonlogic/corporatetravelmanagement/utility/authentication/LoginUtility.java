package com.crimsonlogic.corporatetravelmanagement.utility.authentication;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.utility.common.InputUtility;
import com.crimsonlogic.corporatetravelmanagement.service.authentication.AuthenticationService;

public class LoginUtility {

    private final AuthenticationService authenticationService;

    public LoginUtility(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    public LoginUser loginMenu() {

        System.out.println("\n========== LOGIN ==========");

        String username =
                InputUtility.readString(
                        "Username : "
                );

        String password =
                InputUtility.readString(
                        "Password : "
                );

        LoginUser loginUser =
                authenticationService.login(
                        username,
                        password
                );

        if (loginUser == null) {

            System.out.println(
                    "Invalid Username or Password."
            );

            return null;
        }

        if (!loginUser.isActive()) {

            System.out.println(
                    "User account is inactive."
            );

            return null;
        }

        System.out.println(
                "\nWelcome " +
                        loginUser.getUsername() +
                        " (" +
                        loginUser.getRole() +
                        ")"
        );

        return loginUser;
    }

//    public void logout() {
//
//        authenticationService.logout();
//
//        System.out.println(
//                "Logged out successfully."
//        );
//    }

}