package com.marcinorlikowski.loyaltyprogramsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateLoyaltyProgramCommand(
        @NotBlank
        String name,
        @NotBlank
        String description,
        @NotNull
        PeriodDto validityPeriod
) {
}
