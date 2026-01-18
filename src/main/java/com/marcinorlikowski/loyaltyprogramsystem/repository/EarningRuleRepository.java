package com.marcinorlikowski.loyaltyprogramsystem.repository;

import com.marcinorlikowski.loyaltyprogramsystem.model.EarningRule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EarningRuleRepository extends JpaRepository<EarningRule, Long> {
}
