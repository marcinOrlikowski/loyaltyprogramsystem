package com.marcinorlikowski.loyaltyprogramsystem.dto;

import com.marcinorlikowski.loyaltyprogramsystem.model.TransactionType;

import java.time.LocalDateTime;

public record PointsTransactionDto(
        Long id,
        TransactionType transactionType,
        int points,
        String desc,
        LocalDateTime transactionTime,
        int balanceAfterTransaction,
        String earningRuleName,
        String rewardName
) {
}
