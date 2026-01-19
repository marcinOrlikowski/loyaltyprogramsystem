package com.marcinorlikowski.loyaltyprogramsystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record UpdateCampaignCommand(
        String description,
        @NotNull
        PeriodDto activityPeriod,
        @Min(0)
        float multiplier,
        @Min(0)
        int extraPoints
) {
}
