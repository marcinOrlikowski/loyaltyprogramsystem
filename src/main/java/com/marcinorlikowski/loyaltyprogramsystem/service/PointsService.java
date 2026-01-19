package com.marcinorlikowski.loyaltyprogramsystem.service;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CreatePointsTransactionCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.PointsTransactionDto;
import com.marcinorlikowski.loyaltyprogramsystem.mapper.PointsTransactionMapper;
import com.marcinorlikowski.loyaltyprogramsystem.model.PointsTransaction;
import com.marcinorlikowski.loyaltyprogramsystem.repository.PointsTransactionRepository;
import com.marcinorlikowski.loyaltyprogramsystem.utils.ErrorMessages;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class PointsService {
    private final PointsTransactionMapper pointsTransactionMapper;
    private final PointsTransactionRepository pointsTransactionRepository;

    public List<PointsTransactionDto> getAll() {
        List<PointsTransaction> pointsTransactions = pointsTransactionRepository.findAll();
        return pointsTransactionMapper.toDto(pointsTransactions);
    }

    public PointsTransactionDto createPointsTransaction(CreatePointsTransactionCommand command) {
        Objects.requireNonNull(command, ErrorMessages.nullMessage());
        PointsTransaction pointsTransaction = pointsTransactionMapper.toEntity(command);
        PointsTransaction saved = pointsTransactionRepository.save(pointsTransaction);
        return pointsTransactionMapper.toDto(saved);
    }
}
