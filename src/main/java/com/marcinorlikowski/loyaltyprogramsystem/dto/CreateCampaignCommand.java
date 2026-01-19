package com.marcinorlikowski.loyaltyprogramsystem.dto;

import com.marcinorlikowski.loyaltyprogramsystem.model.EarningEventType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateCampaignCommand(
        @NotBlank
        String name,
        String description,
        @NotNull
        PeriodDto activityPeriod,
        @Min(0)
        float multiplier,
        @Min(0)
        int extraPoints,
        @NotNull
        EarningEventType targetEventType,
        Long loyaltyProgramId
) {
}
