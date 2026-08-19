package com.crimsonlogic.corporatetravelmanagement.service.authentication;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;

public interface IAuthenticationService {

    LoginUser login(
            String username,
            String password
    );
}