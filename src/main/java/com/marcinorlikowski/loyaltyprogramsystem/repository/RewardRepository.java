package com.marcinorlikowski.loyaltyprogramsystem.repository;

import com.marcinorlikowski.loyaltyprogramsystem.model.Reward;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RewardRepository extends JpaRepository<Reward, Long> {
}
