package com.marcinorlikowski.loyaltyprogramsystem.dto;

import jakarta.validation.constraints.Min;

public record UpdateRewardCommand(
        String desc,
        @Min(1)
        int priceInPoints,
        PeriodDto availabilityPeriod,
        boolean isActive
) {
}
