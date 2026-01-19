package com.marcinorlikowski.loyaltyprogramsystem.exception;

public class EarningRuleNotFoundException extends RuntimeException {
    public EarningRuleNotFoundException() {
        super("ERROR - Earning rule not found");
    }
}
