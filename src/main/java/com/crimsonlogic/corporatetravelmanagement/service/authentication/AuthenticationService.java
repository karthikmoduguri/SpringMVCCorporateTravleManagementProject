package com.crimsonlogic.corporatetravelmanagement.service.authentication;

import com.crimsonlogic.corporatetravelmanagement.mapper.UserMapper;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.PasswordUtility;

public class AuthenticationService
        implements IAuthenticationService {

    private final UserMapper userMapper;

    public AuthenticationService(
            UserMapper userMapper) {

        this.userMapper = userMapper;
    }

    // ========================================
    // LOGIN
    // ========================================

    @Override
    public LoginUser login(
            String username,
            String password) {

        // ============================================
        // GET USER USING USERNAME
        // ============================================

        LoginUser loginUser =
                userMapper.findByUsername(username);

        if (loginUser == null) {
            return null;
        }

        // ============================================
        // CHECK PASSWORD
        // ============================================

        boolean passwordMatches =
                PasswordUtility.verifyPassword(
                        password,
                        loginUser.getPassword()
                );

        if (!passwordMatches) {
            return null;
        }

        // ============================================
        // CHECK ACTIVE STATUS
        // ============================================

        if (!loginUser.isActive()) {
            return null;
        }

        // ============================================
        // LOGIN SUCCESS
        // ============================================

        return loginUser;
    }
}