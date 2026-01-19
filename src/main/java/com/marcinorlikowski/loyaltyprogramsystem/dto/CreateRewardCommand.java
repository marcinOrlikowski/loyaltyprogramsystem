package com.marcinorlikowski.loyaltyprogramsystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateRewardCommand(
        @NotBlank
        String name,
        String desc,
        @Min(1)
        int priceInPoints,
        PeriodDto availabilityPeriod,
        boolean isActive
) {
}
