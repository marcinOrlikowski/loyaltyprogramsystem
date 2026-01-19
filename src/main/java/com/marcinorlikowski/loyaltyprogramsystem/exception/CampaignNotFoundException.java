package com.marcinorlikowski.loyaltyprogramsystem.exception;

public class CampaignNotFoundException extends RuntimeException {
    public CampaignNotFoundException() {
        super("ERROR - Campaign not found");
    }
}
