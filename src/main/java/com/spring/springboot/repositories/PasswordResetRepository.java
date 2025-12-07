package com.spring.springboot.repositories;

import com.spring.springboot.models.PasswordReset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PasswordResetRepository extends JpaRepository<PasswordReset, Long> {

    Optional<PasswordReset> findByPhone(String phone);

    Optional<PasswordReset> findByToken(String token);

    Optional<PasswordReset> findByPhoneAndResetCode(String phone, Integer resetCode);
}
