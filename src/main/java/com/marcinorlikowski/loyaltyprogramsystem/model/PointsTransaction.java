package com.marcinorlikowski.loyaltyprogramsystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "POINTS_TRANSACTIONS")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PointsTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(value = EnumType.STRING)
    private TransactionType transactionType;
    private int points;
    private String desc;
    @CreationTimestamp
    private LocalDateTime transactionTime;
    private int balanceAfterTransaction;
    @ManyToOne(optional = false)
    @JoinColumn(name = "membership_id")
    private Membership membership;
    @ManyToOne
    private EarningRule earningRule;
    @ManyToOne
    private Reward reward;
}
