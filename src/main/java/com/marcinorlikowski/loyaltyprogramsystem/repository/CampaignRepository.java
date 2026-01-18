package com.marcinorlikowski.loyaltyprogramsystem.repository;

import com.marcinorlikowski.loyaltyprogramsystem.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampaignRepository extends JpaRepository<Campaign, Long> {
}
