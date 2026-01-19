package com.marcinorlikowski.loyaltyprogramsystem.service;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CreateLoyaltyProgramCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.LoyaltyProgramDto;
import com.marcinorlikowski.loyaltyprogramsystem.dto.PeriodDto;
import com.marcinorlikowski.loyaltyprogramsystem.dto.UpdateLoyaltyProgramCommand;
import com.marcinorlikowski.loyaltyprogramsystem.exception.LoyaltyProgramNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.mapper.LoyaltyProgramMapper;
import com.marcinorlikowski.loyaltyprogramsystem.mapper.PeriodMapper;
import com.marcinorlikowski.loyaltyprogramsystem.model.LoyaltyProgram;
import com.marcinorlikowski.loyaltyprogramsystem.model.Period;
import com.marcinorlikowski.loyaltyprogramsystem.repository.LoyaltyProgramRepository;
import com.marcinorlikowski.loyaltyprogramsystem.utils.ErrorMessages;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class LoyaltyProgramService {
    private final LoyaltyProgramMapper loyaltyProgramMapper;
    private final PeriodMapper periodMapper;
    private final LoyaltyProgramRepository loyaltyProgramRepository;

    public List<LoyaltyProgramDto> getAll() {
        List<LoyaltyProgram> loyaltyPrograms = loyaltyProgramRepository.findAll();
        return loyaltyProgramMapper.toDto(loyaltyPrograms);
    }

    public LoyaltyProgramDto createProgram(CreateLoyaltyProgramCommand command) {
        Objects.requireNonNull(command, ErrorMessages.nullMessage());
        LoyaltyProgram program = loyaltyProgramMapper.toEntity(command);
        LoyaltyProgram saved = loyaltyProgramRepository.save(program);
        return loyaltyProgramMapper.toDto(saved);
    }

    public void deleteProgram(Long loyaltyProgramId) {
        Objects.requireNonNull(loyaltyProgramId, ErrorMessages.nullMessage());
        LoyaltyProgram loyaltyProgram = loyaltyProgramRepository.findById(loyaltyProgramId)
                .orElseThrow(LoyaltyProgramNotFoundException::new);
        loyaltyProgramRepository.delete(loyaltyProgram);
    }

    public LoyaltyProgramDto updateProgram(UpdateLoyaltyProgramCommand command, Long loyaltyProgramId) {
        Objects.requireNonNull(loyaltyProgramId, ErrorMessages.nullMessage());
        Objects.requireNonNull(command, ErrorMessages.nullMessage());
        LoyaltyProgram loyaltyProgram = loyaltyProgramRepository.findById(loyaltyProgramId)
                .orElseThrow(LoyaltyProgramNotFoundException::new);
        PeriodDto periodDto = command.validityPeriod();
        Period period = periodMapper.toEntity(periodDto);
        loyaltyProgram.updateLoyaltyProgram(command, period);
        LoyaltyProgram updated = loyaltyProgramRepository.save(loyaltyProgram);
        return loyaltyProgramMapper.toDto(updated);
    }
}
