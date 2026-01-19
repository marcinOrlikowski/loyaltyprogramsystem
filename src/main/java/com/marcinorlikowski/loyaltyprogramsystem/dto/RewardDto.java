package com.marcinorlikowski.loyaltyprogramsystem.dto;

public record RewardDto(
        Long id,
        String name,
        String desc,
        int priceInPoints,
        PeriodDto availabilityPeriod,
        boolean isActive
) {
}
