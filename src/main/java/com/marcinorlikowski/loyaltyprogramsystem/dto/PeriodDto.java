package com.marcinorlikowski.loyaltyprogramsystem.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record PeriodDto(
        @NotNull
        LocalDate startDate,
        @NotNull
        LocalDate endDate
) {
}
