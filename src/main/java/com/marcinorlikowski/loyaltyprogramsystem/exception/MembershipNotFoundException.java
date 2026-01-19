package com.marcinorlikowski.loyaltyprogramsystem.exception;

public class MembershipNotFoundException extends RuntimeException {
    public MembershipNotFoundException() {
        super("ERROR - Membership not found");
    }
}
