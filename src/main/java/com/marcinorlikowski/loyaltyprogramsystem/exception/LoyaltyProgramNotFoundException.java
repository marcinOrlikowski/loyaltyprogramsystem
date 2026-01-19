package com.marcinorlikowski.loyaltyprogramsystem.exception;

public class LoyaltyProgramNotFoundException extends RuntimeException {
    public LoyaltyProgramNotFoundException() {
        super("ERROR - Loyalty program not found");
    }
}
