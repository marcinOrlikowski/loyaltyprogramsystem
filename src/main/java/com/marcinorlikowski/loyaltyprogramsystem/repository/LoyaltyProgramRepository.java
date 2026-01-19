package com.marcinorlikowski.loyaltyprogramsystem.repository;

import com.marcinorlikowski.loyaltyprogramsystem.model.LoyaltyProgram;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LoyaltyProgramRepository extends JpaRepository<LoyaltyProgram, Long> {
    public Optional<LoyaltyProgram> findByName(String name);
}
