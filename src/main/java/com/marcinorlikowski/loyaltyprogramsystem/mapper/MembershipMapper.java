package com.marcinorlikowski.loyaltyprogramsystem.mapper;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CreateMembershipCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.MembershipDto;
import com.marcinorlikowski.loyaltyprogramsystem.model.Membership;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MembershipMapper {
    MembershipDto toDto(Membership membership);

    List<MembershipDto> toDto(List<Membership> memberships);

    Membership toEntity(CreateMembershipCommand command);
}
