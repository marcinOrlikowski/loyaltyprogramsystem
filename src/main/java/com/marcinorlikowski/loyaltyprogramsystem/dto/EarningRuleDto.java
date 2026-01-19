package com.marcinorlikowski.loyaltyprogramsystem.dto;

import com.marcinorlikowski.loyaltyprogramsystem.model.EarningEventType;

public record EarningRuleDto(
        Long id,
        String name,
        EarningEventType earningEventType,
        int numberOfPoints,
        boolean isActive
) {
}
