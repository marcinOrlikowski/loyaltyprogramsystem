package com.marcinorlikowski.loyaltyprogramsystem.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Future;

import java.time.LocalDate;

@Embeddable
public class Period {
    private final LocalDate startDate;
    @Future
    private final LocalDate endDate;

    public Period(LocalDate startDate, LocalDate endDate) {
        if (startDate.isBefore(endDate)) {
            throw new IllegalArgumentException("ERROR - End date must be after start date");
        }
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public boolean isNowActive() {
        LocalDate now = LocalDate.now();
        return now.isAfter(startDate) && now.isBefore(endDate);
    }
}
