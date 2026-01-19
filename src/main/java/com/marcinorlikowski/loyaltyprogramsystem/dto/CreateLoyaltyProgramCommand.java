package com.marcinorlikowski.loyaltyprogramsystem.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateLoyaltyProgramCommand(
        @NotBlank String name,
        String description,
        PeriodDto periodDto
) {
}
