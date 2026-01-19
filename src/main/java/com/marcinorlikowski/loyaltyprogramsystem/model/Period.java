package com.marcinorlikowski.loyaltyprogramsystem.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Future;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Period {
    private LocalDate startDate;
    @Future
    private LocalDate endDate;

    public static Period of(LocalDate startDate, LocalDate endDate) {
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("ERROR - End date must be after start date");
        }
        return new Period(startDate, endDate);
    }

    public boolean isNowActive() {
        LocalDate now = LocalDate.now();
        return now.isAfter(startDate) && now.isBefore(endDate);
    }
}
