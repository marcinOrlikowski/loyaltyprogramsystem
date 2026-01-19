package com.marcinorlikowski.loyaltyprogramsystem.model;

import com.marcinorlikowski.loyaltyprogramsystem.dto.UpdateRewardCommand;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "REWARDS")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Reward {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String name;
    private String desc;
    @Min(1)
    private int priceInPoints;
    @Embedded
    private Period availabilityPeriod;
    private boolean isActive;
    @ManyToOne
    private LoyaltyProgram loyaltyProgram;
    @OneToMany(mappedBy = "reward")
    private List<PointsTransaction> pointsTransactions = new ArrayList<>();

    public void updateReward(UpdateRewardCommand command, Period period) {
        this.desc = command.desc();
        this.priceInPoints = command.priceInPoints();
        this.availabilityPeriod = period;
        this.isActive = command.isActive();
    }
}
