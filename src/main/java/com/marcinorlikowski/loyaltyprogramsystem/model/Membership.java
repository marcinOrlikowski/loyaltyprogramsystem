package com.marcinorlikowski.loyaltyprogramsystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "MEMBERSHIPS",
        uniqueConstraints = @UniqueConstraint(
                name = "UniqueUserAndProgram",
                columnNames = {"user_id", "program_id"}
        )
)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Membership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne
    @JoinColumn(name = "program_id")
    private LoyaltyProgram loyaltyProgram;
    private LocalDateTime joinDate;
    private int pointsBalance;
    @OneToMany(mappedBy = "membership", cascade = CascadeType.ALL)
    private List<PointsTransaction> transactions = new ArrayList<>();
}
