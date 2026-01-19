package com.marcinorlikowski.loyaltyprogramsystem.dto;

import com.marcinorlikowski.loyaltyprogramsystem.model.TransactionType;
import jakarta.validation.constraints.NotNull;

public record CreatePointsTransactionCommand(
        @NotNull
        TransactionType transactionType,
        int points,
        String desc,
        @NotNull
        Long membershipId,
        Long earningRuleId,
        Long rewardId
) {
}
