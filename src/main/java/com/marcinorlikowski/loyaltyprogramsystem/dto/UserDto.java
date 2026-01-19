package com.marcinorlikowski.loyaltyprogramsystem.dto;

import java.time.LocalDateTime;

public record UserDto(Long id,
                      String firstName,
                      String lastName,
                      String email,
                      LocalDateTime registrationDate) {
}
