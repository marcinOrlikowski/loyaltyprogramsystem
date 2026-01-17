package com.marcinorlikowski.loyaltyprogramsystem.exception;

public class ProgramExpiredException extends RuntimeException {
    public ProgramExpiredException(String message) {
        super(message);
    }
}
