package com.spring.springboot.services.implementations;

import com.spring.springboot.models.PasswordReset;
import com.spring.springboot.repositories.PasswordResetRepository;
import com.spring.springboot.services.interfaces.PasswordResetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PasswordResetServiceImpl implements PasswordResetService {
    private final PasswordResetRepository passwordResetRepository;

    private String generateToken() {
        return UUID.randomUUID().toString();
    }

    private Integer generateResetCode() {
        return new Random().nextInt(900000) + 100000;
    }

    @Override
    @Transactional
    public PasswordReset initiateReset(String phone) {
        passwordResetRepository.findByPhone(phone).ifPresent(passwordResetRepository::delete);

        PasswordReset newRequest = PasswordReset.builder()
                .phone(phone)
                .token(generateToken())
                .resetCode(generateResetCode())
                .build();

        PasswordReset savedRequest = passwordResetRepository.save(newRequest);


        return savedRequest;
    }

    @Override
    public Optional<PasswordReset> findByPhoneAndResetCode(String phone, Integer resetCode) {
        return passwordResetRepository.findByPhoneAndResetCode(phone, resetCode);
    }

    @Override
    public PasswordReset save(PasswordReset passwordReset) {
        if (passwordReset.getCreatedAt() == null) {
            passwordReset.setCreatedAt(LocalDateTime.now());
        }
        passwordReset.setUpdatedAt(LocalDateTime.now());

        return passwordResetRepository.save(passwordReset);
    }

    @Override
    public Optional<PasswordReset> findByPhone(String phone) {
        return passwordResetRepository.findByPhone(phone);
    }

    @Override
    public Optional<PasswordReset> findByToken(String token) {
        return passwordResetRepository.findByToken(token);
    }

    @Override
    public boolean isExists(Long id) {
        return passwordResetRepository.existsById(id);
    }

    @Override
    public void delete(Long id) {
        passwordResetRepository.deleteById(id);
    }
}
