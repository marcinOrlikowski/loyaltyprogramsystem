package com.marcinorlikowski.loyaltyprogramsystem.exception;

public class RewardNotFoundException extends RuntimeException {
    public RewardNotFoundException() {
        super("ERROR - Reward not found");
    }
}
