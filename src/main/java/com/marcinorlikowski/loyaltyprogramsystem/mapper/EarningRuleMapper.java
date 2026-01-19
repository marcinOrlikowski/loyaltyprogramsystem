package com.marcinorlikowski.loyaltyprogramsystem.mapper;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CreateEarningRuleCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.EarningRuleDto;
import com.marcinorlikowski.loyaltyprogramsystem.model.EarningRule;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EarningRuleMapper {
    EarningRuleDto toDto(EarningRule earningRule);

    List<EarningRuleDto> toDto(List<EarningRule> earningRules);

    EarningRule toEntity(CreateEarningRuleCommand command);
}
