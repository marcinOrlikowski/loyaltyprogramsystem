package com.marcinorlikowski.loyaltyprogramsystem.exception;

public class InsufficientPointsException extends RuntimeException {
    public InsufficientPointsException(String message) {
        super(message);
    }
}
