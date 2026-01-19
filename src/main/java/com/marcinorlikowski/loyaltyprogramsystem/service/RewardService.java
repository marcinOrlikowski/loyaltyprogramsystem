package com.marcinorlikowski.loyaltyprogramsystem.service;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CreateRewardCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.PeriodDto;
import com.marcinorlikowski.loyaltyprogramsystem.dto.RewardDto;
import com.marcinorlikowski.loyaltyprogramsystem.dto.UpdateRewardCommand;
import com.marcinorlikowski.loyaltyprogramsystem.exception.LoyaltyProgramNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.exception.RewardNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.mapper.PeriodMapper;
import com.marcinorlikowski.loyaltyprogramsystem.mapper.RewardMapper;
import com.marcinorlikowski.loyaltyprogramsystem.model.LoyaltyProgram;
import com.marcinorlikowski.loyaltyprogramsystem.model.Period;
import com.marcinorlikowski.loyaltyprogramsystem.model.Reward;
import com.marcinorlikowski.loyaltyprogramsystem.repository.LoyaltyProgramRepository;
import com.marcinorlikowski.loyaltyprogramsystem.repository.RewardRepository;
import com.marcinorlikowski.loyaltyprogramsystem.utils.ErrorMessages;
import com.marcinorlikowski.loyaltyprogramsystem.utils.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class RewardService {
    private final RewardMapper rewardMapper;
    private final PeriodMapper periodMapper;
    private final RewardRepository rewardRepository;
    private final LoyaltyProgramRepository loyaltyProgramRepository;

    public List<RewardDto> getAll() {
        List<Reward> rewards = rewardRepository.findAll();
        return rewardMapper.toDto(rewards);
    }

    public RewardDto createReward(Long loyaltyProgramId, CreateRewardCommand command) {
        Objects.requireNonNull(loyaltyProgramId, ErrorMessages.nullMessage());
        Objects.requireNonNull(command, ErrorMessages.nullMessage());
        LoyaltyProgram loyaltyProgram = loyaltyProgramRepository.findById(loyaltyProgramId)
                .orElseThrow(LoyaltyProgramNotFoundException::new);
        Reward reward = rewardMapper.toEntity(command);
        reward.setLoyaltyProgram(loyaltyProgram);
        Reward saved = rewardRepository.save(reward);
        return rewardMapper.toDto(saved);
    }

    public void deleteReward(Long rewardId) {
        Objects.requireNonNull(rewardId, ErrorMessages.nullMessage());
        Reward reward = rewardRepository.findById(rewardId)
                .orElseThrow(RewardNotFoundException::new);
        rewardRepository.delete(reward);
    }

    public RewardDto updateReward(Long rewardId, UpdateRewardCommand command) {
        Objects.requireNonNull(rewardId, ErrorMessages.nullMessage());
        Objects.requireNonNull(command, ErrorMessages.nullMessage());
        Reward reward = rewardRepository.findById(rewardId)
                .orElseThrow(RewardNotFoundException::new);
        PeriodDto periodDto = command.availabilityPeriod();
        Period period = periodMapper.toEntity(periodDto);
        reward.updateReward(command, period);
        Reward updated = rewardRepository.save(reward);
        return rewardMapper.toDto(updated);
    }
}
