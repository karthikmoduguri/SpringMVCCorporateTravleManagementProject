package com.crimsonlogic.corporatetravelmanagement.authorization;

public class AuthorizationException
        extends RuntimeException{

    public AuthorizationException(
            String message){

        super(message);
    }
}
