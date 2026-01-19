package com.marcinorlikowski.loyaltyprogramsystem.dto;

import jakarta.validation.constraints.NotNull;

public record CreateMembershipCommand(
        @NotNull
        Long userId,
        @NotNull
        Long loyaltyProgramId
) {
}
