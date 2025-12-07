package com.spring.springboot.services.interfaces;

import com.spring.springboot.models.PasswordReset;

import java.util.Optional;

public interface PasswordResetService {
    PasswordReset save(PasswordReset passwordReset);

    Optional<PasswordReset> findByPhone(String phone);

    Optional<PasswordReset> findByToken(String token);

    Optional<PasswordReset> findByPhoneAndResetCode(String phone, Integer resetCode);

    boolean isExists(Long id);

    void delete(Long id);

    PasswordReset initiateReset(String phone);
}
