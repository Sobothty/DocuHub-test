package com.testing.min_io.repository;

import com.testing.min_io.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByPhoneNumber(String phoneNumber);
    Optional<User> findByEmailAndTelegramIdIsNotNull(String email);
}
