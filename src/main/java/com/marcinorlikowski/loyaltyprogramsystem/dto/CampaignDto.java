package com.marcinorlikowski.loyaltyprogramsystem.dto;

import com.marcinorlikowski.loyaltyprogramsystem.model.EarningEventType;

public record CampaignDto(
        Long id,
        String name,
        String description,
        PeriodDto activityPeriod,
        float multiplier,
        int extraPoints,
        EarningEventType targetEventType
) {
}
