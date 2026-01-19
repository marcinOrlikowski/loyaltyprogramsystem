package com.marcinorlikowski.loyaltyprogramsystem.service;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CreateEarningRuleCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.EarningRuleDto;
import com.marcinorlikowski.loyaltyprogramsystem.dto.UpdateEarningRuleCommand;
import com.marcinorlikowski.loyaltyprogramsystem.exception.EarningRuleNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.exception.LoyaltyProgramNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.mapper.EarningRuleMapper;
import com.marcinorlikowski.loyaltyprogramsystem.model.EarningRule;
import com.marcinorlikowski.loyaltyprogramsystem.model.LoyaltyProgram;
import com.marcinorlikowski.loyaltyprogramsystem.repository.EarningRuleRepository;
import com.marcinorlikowski.loyaltyprogramsystem.repository.LoyaltyProgramRepository;
import com.marcinorlikowski.loyaltyprogramsystem.utils.ErrorMessages;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EarningRuleService {
    private final EarningRuleRepository earningRuleRepository;
    private final LoyaltyProgramRepository loyaltyProgramRepository;
    private final EarningRuleMapper earningRuleMapper;

    public List<EarningRuleDto> getAll() {
        List<EarningRule> earningRules = earningRuleRepository.findAll();
        return earningRuleMapper.toDto(earningRules);
    }

    public EarningRuleDto createEarningRule(Long loyaltyProgramId, CreateEarningRuleCommand command) {
        Objects.requireNonNull(loyaltyProgramId, ErrorMessages.nullMessage());
        Objects.requireNonNull(command, ErrorMessages.nullMessage());
        LoyaltyProgram loyaltyProgram = loyaltyProgramRepository.findById(loyaltyProgramId)
                .orElseThrow(
                        LoyaltyProgramNotFoundException::new
                );
        EarningRule earningRule = earningRuleMapper.toEntity(command);
        earningRule.setLoyaltyProgram(loyaltyProgram);
        EarningRule saved = earningRuleRepository.save(earningRule);
        return earningRuleMapper.toDto(saved);
    }

    public void deleteEarningRule(Long earningRuleId) {
        Objects.requireNonNull(earningRuleId, ErrorMessages.nullMessage());
        EarningRule earningRule = earningRuleRepository.findById(earningRuleId)
                .orElseThrow(EarningRuleNotFoundException::new);
        earningRuleRepository.delete(earningRule);
    }

    public EarningRuleDto updateEarningRule(Long earningRuleId, UpdateEarningRuleCommand command) {
        Objects.requireNonNull(earningRuleId, ErrorMessages.nullMessage());
        Objects.requireNonNull(command, ErrorMessages.nullMessage());
        EarningRule earningRule = earningRuleRepository.findById(earningRuleId)
                .orElseThrow(EarningRuleNotFoundException::new);
        earningRule.updateEarningRule(command);
        EarningRule updated = earningRuleRepository.save(earningRule);
        return earningRuleMapper.toDto(updated);
    }
}
