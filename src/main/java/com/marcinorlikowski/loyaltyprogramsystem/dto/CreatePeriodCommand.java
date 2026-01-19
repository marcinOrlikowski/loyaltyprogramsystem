package com.marcinorlikowski.loyaltyprogramsystem.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreatePeriodCommand(
        @NotNull
        LocalDate startDate,
        @NotNull
        LocalDate endDate
) {}
