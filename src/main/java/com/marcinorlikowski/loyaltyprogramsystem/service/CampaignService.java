package com.marcinorlikowski.loyaltyprogramsystem.service;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CampaignDto;
import com.marcinorlikowski.loyaltyprogramsystem.dto.CreateCampaignCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.PeriodDto;
import com.marcinorlikowski.loyaltyprogramsystem.dto.UpdateCampaignCommand;
import com.marcinorlikowski.loyaltyprogramsystem.exception.CampaignNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.exception.LoyaltyProgramNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.mapper.CampaignMapper;
import com.marcinorlikowski.loyaltyprogramsystem.mapper.PeriodMapper;
import com.marcinorlikowski.loyaltyprogramsystem.model.Campaign;
import com.marcinorlikowski.loyaltyprogramsystem.model.LoyaltyProgram;
import com.marcinorlikowski.loyaltyprogramsystem.model.Period;
import com.marcinorlikowski.loyaltyprogramsystem.repository.CampaignRepository;
import com.marcinorlikowski.loyaltyprogramsystem.repository.LoyaltyProgramRepository;
import com.marcinorlikowski.loyaltyprogramsystem.utils.ErrorMessages;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CampaignService {
    private final CampaignRepository campaignRepository;
    private final LoyaltyProgramRepository loyaltyProgramRepository;
    private final CampaignMapper campaignMapper;
    private final PeriodMapper periodMapper;

    public List<CampaignDto> getAll() {
        List<Campaign> campaigns = campaignRepository.findAll();
        return campaignMapper.toDto(campaigns);
    }

    public CampaignDto createCampaign(CreateCampaignCommand command) {
        Objects.requireNonNull(command, ErrorMessages.nullMessage());
        Campaign campaign = campaignMapper.toEntity(command);
        if (command.loyaltyProgramId() != null) {
            LoyaltyProgram loyaltyProgram = loyaltyProgramRepository.findById(command.loyaltyProgramId())
                    .orElseThrow(LoyaltyProgramNotFoundException::new);
            campaign.setLoyaltyProgram(loyaltyProgram);
        }
        Campaign saved = campaignRepository.save(campaign);
        return campaignMapper.toDto(saved);
    }

    public void deleteCampaign(Long campaignId) {
        Objects.requireNonNull(campaignId, ErrorMessages.nullMessage());
        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(CampaignNotFoundException::new);
        campaignRepository.delete(campaign);
    }

    public CampaignDto updateCampaign(Long campaignId, UpdateCampaignCommand command) {
        Objects.requireNonNull(campaignId, ErrorMessages.nullMessage());
        Objects.requireNonNull(command, ErrorMessages.nullMessage());
        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(CampaignNotFoundException::new);
        PeriodDto periodDto = command.activityPeriod();
        Period period = periodMapper.toEntity(periodDto);
        campaign.updateCampaign(command, period);
        Campaign updated = campaignRepository.save(campaign);
        return campaignMapper.toDto(updated);
    }
}
