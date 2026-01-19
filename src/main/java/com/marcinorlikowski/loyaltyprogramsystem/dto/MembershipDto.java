package com.marcinorlikowski.loyaltyprogramsystem.dto;

import java.time.LocalDateTime;

public record MembershipDto(
        Long id,
        Long userId,
        Long loyaltyProgramId,
        String loyaltyProgramName,
        LocalDateTime joinDate,
        int pointsBalance
) {
}
