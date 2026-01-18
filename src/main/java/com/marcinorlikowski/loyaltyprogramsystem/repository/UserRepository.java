package com.marcinorlikowski.loyaltyprogramsystem.repository;

import com.marcinorlikowski.loyaltyprogramsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
