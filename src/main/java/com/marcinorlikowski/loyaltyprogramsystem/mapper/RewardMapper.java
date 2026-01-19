package com.marcinorlikowski.loyaltyprogramsystem.mapper;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CreateRewardCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.RewardDto;
import com.marcinorlikowski.loyaltyprogramsystem.model.Reward;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {PeriodMapper.class})
public interface RewardMapper {
    RewardDto toDto(Reward reward);

    List<RewardDto> toDto(List<Reward> rewards);

    Reward toEntity(CreateRewardCommand command);
}
