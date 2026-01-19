package com.marcinorlikowski.loyaltyprogramsystem.service;

import com.marcinorlikowski.loyaltyprogramsystem.dto.MembershipDto;
import com.marcinorlikowski.loyaltyprogramsystem.exception.LoyaltyProgramNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.exception.MembershipNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.exception.UserNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.mapper.MembershipMapper;
import com.marcinorlikowski.loyaltyprogramsystem.model.LoyaltyProgram;
import com.marcinorlikowski.loyaltyprogramsystem.model.Membership;
import com.marcinorlikowski.loyaltyprogramsystem.model.User;
import com.marcinorlikowski.loyaltyprogramsystem.repository.LoyaltyProgramRepository;
import com.marcinorlikowski.loyaltyprogramsystem.repository.MembershipRepository;
import com.marcinorlikowski.loyaltyprogramsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MembershipService {
    private final MembershipMapper membershipMapper;
    private final MembershipRepository membershipRepository;
    private final UserRepository userRepository;
    private final LoyaltyProgramRepository loyaltyProgramRepository;

    public List<MembershipDto> getAll() {
        List<Membership> memberships = membershipRepository.findAll();
        return membershipMapper.toDto(memberships);
    }

    public MembershipDto createMembership(Long userId, Long loyaltyProgramId) {
        Membership membership = new Membership();
        User user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
        LoyaltyProgram loyaltyProgram = loyaltyProgramRepository.findById(loyaltyProgramId)
                .orElseThrow(LoyaltyProgramNotFoundException::new);
        membership.setUser(user);
        membership.setLoyaltyProgram(loyaltyProgram);
        membership.setJoinDate(LocalDateTime.now());
        membership.setPointsBalance(0);
        user.getMemberships().add(membership);
        Membership saved = membershipRepository.save(membership);
        return membershipMapper.toDto(saved);
    }

    public void deleteMembership(Long userId, Long loyaltyProgramId) {
        Membership membership = membershipRepository.findByUserIdAndLoyaltyProgramId(userId, loyaltyProgramId)
                .orElseThrow(MembershipNotFoundException::new);
        User user = membership.getUser();
        user.getMemberships().remove(membership);
        membershipRepository.delete(membership);
    }
}
