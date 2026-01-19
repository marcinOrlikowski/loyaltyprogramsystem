package com.marcinorlikowski.loyaltyprogramsystem.model;

import com.marcinorlikowski.loyaltyprogramsystem.dto.UpdateCampaignCommand;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "CAMPAIGNS")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Campaign {
    private final static float DEFAULT_MULTIPLIER = 1.0f;
    private final static int DEFAULT_EXTRA_POINTS = 0;
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String description;
    @Embedded
    private Period activityPeriod;
    private float multiplier = DEFAULT_MULTIPLIER;
    private int extraPoints = DEFAULT_EXTRA_POINTS;
    @Enumerated(value = EnumType.STRING)
    private EarningEventType targetEventType;
    @ManyToOne
    private LoyaltyProgram loyaltyProgram;

    public void updateCampaign(UpdateCampaignCommand command, Period period) {
        this.description = command.description();
        this.activityPeriod = period;
        this.multiplier = command.multiplier();
        this.extraPoints = command.extraPoints();
    }
}
