package com.marcinorlikowski.loyaltyprogramsystem.exception;

public class EmailAlreadyUsedException extends RuntimeException {
    public EmailAlreadyUsedException() {
        super("ERROR - User with this email already exists");
    }
}
