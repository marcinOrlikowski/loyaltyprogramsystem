package com.marcinorlikowski.loyaltyprogramsystem.dto;

import com.marcinorlikowski.loyaltyprogramsystem.model.EarningEventType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateEarningRuleCommand(
        @NotBlank
        String name,
        @NotNull
        EarningEventType earningEventType,
        @Min(1)
        int numberOfPoints,
        boolean isActive,
        @NotNull
        Long loyaltyProgramId
) {
}
