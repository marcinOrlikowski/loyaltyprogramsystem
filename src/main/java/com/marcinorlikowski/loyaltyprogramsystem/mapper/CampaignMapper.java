package com.marcinorlikowski.loyaltyprogramsystem.mapper;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CampaignDto;
import com.marcinorlikowski.loyaltyprogramsystem.dto.CreateCampaignCommand;
import com.marcinorlikowski.loyaltyprogramsystem.model.Campaign;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {PeriodMapper.class})
public interface CampaignMapper {
    CampaignDto toDto(Campaign campaign);

    List<CampaignDto> toDto(List<Campaign> campaigns);

    Campaign toEntity(CreateCampaignCommand command);
}
