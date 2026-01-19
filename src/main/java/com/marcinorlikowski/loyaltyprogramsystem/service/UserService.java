package com.marcinorlikowski.loyaltyprogramsystem.service;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CreateUserCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.UpdateUserCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.UserDto;
import com.marcinorlikowski.loyaltyprogramsystem.exception.LoyaltyProgramNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.exception.UserNotFoundException;
import com.marcinorlikowski.loyaltyprogramsystem.mapper.UserMapper;
import com.marcinorlikowski.loyaltyprogramsystem.model.LoyaltyProgram;
import com.marcinorlikowski.loyaltyprogramsystem.model.User;
import com.marcinorlikowski.loyaltyprogramsystem.repository.LoyaltyProgramRepository;
import com.marcinorlikowski.loyaltyprogramsystem.repository.UserRepository;
import com.marcinorlikowski.loyaltyprogramsystem.utils.ErrorMessages;
import com.marcinorlikowski.loyaltyprogramsystem.utils.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final LoyaltyProgramRepository loyaltyProgramRepository;
    private final MembershipService membershipService;

    public List<UserDto> getAll() {
        List<User> users = userRepository.findAll();
        return userMapper.toDto(users);
    }

    public UserDto registerUser(CreateUserCommand command) {
        Objects.requireNonNull(command, ErrorMessages.nullMessage());
        Validator.validateIfEmailAlreadyExists(userRepository, command.email());
        User user = userMapper.toEntity(command);
        LoyaltyProgram loyaltyProgram = getLoyaltyProgram(command.loyaltyProgramName());
        membershipService.createMembership(user.getId(), loyaltyProgram.getId());
        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }

    public void deleteUser(Long id) {
        Objects.requireNonNull(id, ErrorMessages.nullMessage());
        User user = userRepository.findById(id)
                .orElseThrow(UserNotFoundException::new);
        userRepository.delete(user);
    }

    public UserDto updateUser(UpdateUserCommand command, Long id) {
        Objects.requireNonNull(id, ErrorMessages.nullMessage());
        Objects.requireNonNull(command, ErrorMessages.nullMessage());
        User user = userRepository.findById(id)
                .orElseThrow(UserNotFoundException::new);
        user.updatePatient(command);
        userRepository.save(user);
        return userMapper.toDto(user);
    }

    private LoyaltyProgram getLoyaltyProgram(String loyaltyProgramName) {
        String programName = Optional.ofNullable(loyaltyProgramName)
                .orElse("Silver");
        return loyaltyProgramRepository.findByName(programName)
                .orElseThrow(LoyaltyProgramNotFoundException::new);
    }
}
