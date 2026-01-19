package com.marcinorlikowski.loyaltyprogramsystem.mapper;


import com.marcinorlikowski.loyaltyprogramsystem.dto.PeriodDto;
import com.marcinorlikowski.loyaltyprogramsystem.model.Period;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PeriodMapper {
    PeriodDto toDto(Period period);

    default Period toEntity(PeriodDto dto) {
        if (dto == null) {
            return null;
        }
        return Period.of(dto.startDate(), dto.endDate());
    }
}
