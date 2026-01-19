package com.marcinorlikowski.loyaltyprogramsystem.model;

import com.marcinorlikowski.loyaltyprogramsystem.dto.UpdateEarningRuleCommand;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "EARNING_RULES")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EarningRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Enumerated(value = EnumType.STRING)
    private EarningEventType earningEventType;
    @Min(1)
    private int numberOfPoints;
    private boolean isActive;
    @ManyToOne
    private LoyaltyProgram loyaltyProgram;

    public void updateEarningRule(UpdateEarningRuleCommand command) {
        this.name = command.name();
        this.earningEventType = command.earningEventType();
        this.numberOfPoints = command.numberOfPoints();
        this.isActive = command.isActive();
    }
}
