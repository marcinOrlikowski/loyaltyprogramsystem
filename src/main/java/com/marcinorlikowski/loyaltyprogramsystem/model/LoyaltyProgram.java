package com.marcinorlikowski.loyaltyprogramsystem.model;

import com.marcinorlikowski.loyaltyprogramsystem.dto.UpdateLoyaltyProgramCommand;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "LOYALTY_PROGRAMS")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class LoyaltyProgram {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    @Column(unique = true)
    private String name;
    private String description;
    private Period validityPeriod;
    @OneToMany(mappedBy = "loyaltyProgram")
    private List<Membership> memberships = new ArrayList<>();
    @OneToMany(mappedBy = "loyaltyProgram", cascade = CascadeType.ALL)
    private List<EarningRule> earningRules = new ArrayList<>();
    @OneToMany(mappedBy = "loyaltyProgram", cascade = CascadeType.ALL)
    private List<Reward> rewards = new ArrayList<>();

    public void updateLoyaltyProgram(UpdateLoyaltyProgramCommand command, Period period) {
        this.name = command.name();
        this.description = command.description();
        this.validityPeriod = period;
    }
}
