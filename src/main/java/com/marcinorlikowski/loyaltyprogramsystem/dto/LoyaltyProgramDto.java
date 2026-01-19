package com.marcinorlikowski.loyaltyprogramsystem.dto;

public record LoyaltyProgramDto(
        Long id,
        String name,
        String description,
        PeriodDto validityPeriod) {
}
