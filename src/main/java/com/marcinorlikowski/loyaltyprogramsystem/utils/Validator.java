package com.marcinorlikowski.loyaltyprogramsystem.utils;

import com.marcinorlikowski.loyaltyprogramsystem.exception.EmailAlreadyUsedException;
import com.marcinorlikowski.loyaltyprogramsystem.repository.UserRepository;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;


@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Validator {

    public static void validateIfEmailAlreadyExists(UserRepository userRepository, String email) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyUsedException();
        }
    }
}
