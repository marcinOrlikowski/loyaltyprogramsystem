package com.marcinorlikowski.loyaltyprogramsystem.mapper;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CreatePointsTransactionCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.PointsTransactionDto;
import com.marcinorlikowski.loyaltyprogramsystem.model.PointsTransaction;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PointsTransactionMapper {
    PointsTransactionDto toDto(PointsTransaction pointsTransaction);

    List<PointsTransactionDto> toDto(List<PointsTransaction> pointsTransactions);

    PointsTransaction toEntity(CreatePointsTransactionCommand command);
}
