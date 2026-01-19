package com.marcinorlikowski.loyaltyprogramsystem.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException() {
        super("ERROR - User not found");
    }
}
