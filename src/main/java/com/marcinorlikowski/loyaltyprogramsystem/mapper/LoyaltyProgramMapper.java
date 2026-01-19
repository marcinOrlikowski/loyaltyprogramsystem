package com.marcinorlikowski.loyaltyprogramsystem.mapper;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CreateLoyaltyProgramCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.LoyaltyProgramDto;
import com.marcinorlikowski.loyaltyprogramsystem.model.LoyaltyProgram;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LoyaltyProgramMapper {
    LoyaltyProgramDto toDto(LoyaltyProgram loyaltyProgram);

    List<LoyaltyProgramDto> toDto(List<LoyaltyProgram> loyaltyPrograms);

    LoyaltyProgram toEntity(CreateLoyaltyProgramCommand command);
}
