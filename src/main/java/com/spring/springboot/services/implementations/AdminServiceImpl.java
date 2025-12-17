package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.responses.TranslatorVerificationResponseDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.mappers.UserMapper;
import com.spring.springboot.models.*;
import com.spring.springboot.repositories.TranslatorProfileRepository;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.repositories.WithdrawalRepository;
import com.spring.springboot.services.interfaces.AdminService;
import com.spring.springboot.services.interfaces.WebSocketNotificationService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private static final Logger log = LoggerFactory.getLogger(AdminServiceImpl.class);

    private final UserRepository userRepository;
    private final TranslatorProfileRepository translatorProfileRepository;
    private final WithdrawalRepository withdrawalRepository;

    private final UserMapper userMapper;
    private final WebSocketNotificationService webSocketNotificationService;

    /* =====================================================
       USER BLOCK / REACTIVATE
       ===================================================== */

    @Override
    @Transactional
    public UserResponeDTO blockUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User not found: " + userId));

        user.setIsActive(false);
        userRepository.save(user);

        return userMapper.toResponseDTO(user);
    }

    @Override
    @Transactional
    public UserResponeDTO reactivateUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User not found: " + userId));

        user.setIsActive(true);
        userRepository.save(user);

        return userMapper.toResponseDTO(user);
    }

    /* =====================================================
       TRANSLATOR VERIFICATION
       ===================================================== */

    @Override
    @Transactional
    public TranslatorVerificationResponseDTO approveTranslator(Long translatorProfileId, String note) {
        TranslatorProfile profile = translatorProfileRepository.findById(translatorProfileId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("TranslatorProfile not found: " + translatorProfileId));

        profile.setVerificationStatus(VerificationStatus.APPROVED);
        profile.setVerificationNote(note);
        profile.setVerifiedAt(LocalDateTime.now());
        translatorProfileRepository.save(profile);

        User owner = userRepository.findByTranslatorProfile(profile)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User for translator profile not found: " + translatorProfileId));

        webSocketNotificationService.notifyUser(
                owner.getId(),
                "TRANSLATOR_VERIFICATION",
                "Verification approved",
                "Your interpreter profile has been approved."
        );

        return TranslatorVerificationResponseDTO.builder()
                .translatorProfileId(profile.getId())
                .verificationStatus(profile.getVerificationStatus())
                .verificationNote(profile.getVerificationNote())
                .verifiedAt(profile.getVerifiedAt())
                .build();
    }

    @Override
    @Transactional
    public TranslatorVerificationResponseDTO rejectTranslator(Long translatorProfileId, String note) {
        TranslatorProfile profile = translatorProfileRepository.findById(translatorProfileId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("TranslatorProfile not found: " + translatorProfileId));

        profile.setVerificationStatus(VerificationStatus.REJECTED);
        profile.setVerificationNote(note);
        profile.setVerifiedAt(LocalDateTime.now());
        translatorProfileRepository.save(profile);

        User owner = userRepository.findByTranslatorProfile(profile)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User for translator profile not found: " + translatorProfileId));

        String msg = "Your interpreter profile was rejected.";
        if (note != null && !note.isBlank()) msg += " " + note;

        webSocketNotificationService.notifyUser(
                owner.getId(),
                "TRANSLATOR_VERIFICATION",
                "Verification rejected",
                msg
        );

        return TranslatorVerificationResponseDTO.builder()
                .translatorProfileId(profile.getId())
                .verificationStatus(profile.getVerificationStatus())
                .verificationNote(profile.getVerificationNote())
                .verifiedAt(profile.getVerifiedAt())
                .build();
    }

    /* =====================================================
       WITHDRAWAL ADMIN REVIEW
       ===================================================== */

    @Override
    @Transactional
    public WithdrawalResponseDTO approveWithdrawal(Long withdrawalId, String note) {
        Withdrawal withdrawal = withdrawalRepository.findById(withdrawalId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Withdrawal not found: " + withdrawalId));

        // PENDING means "waiting for admin review"
        if (withdrawal.getStatus() != WithdrawalStatus.PENDING) {
            throw new IllegalStateException("Withdrawal already reviewed");
        }

        Long userId = withdrawal.getUser().getId();

        // lock user row to update balance safely
        User user = userRepository.findByIdWithLock(userId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User not found: " + userId));

        BigDecimal amount = withdrawal.getAmount();
        BigDecimal balance = user.getBalance();

        if (amount == null) throw new IllegalStateException("Withdrawal amount is null");
        if (balance == null) throw new IllegalStateException("User balance is null");
        if (balance.compareTo(amount) < 0) throw new IllegalStateException("Insufficient balance");

        // Deduct ONLY on admin approval
        user.setBalance(balance.subtract(amount));
        userRepository.save(user);

        withdrawal.setStatus(WithdrawalStatus.APPROVED);
        withdrawal.setReviewNote(note);
        withdrawal.setReviewedAt(LocalDateTime.now());
        withdrawalRepository.save(withdrawal);

        log.info(
                "WITHDRAWAL_APPROVED withdrawalId={} userId={} amount={}",
                withdrawalId,
                user.getId(),
                amount
        );

        webSocketNotificationService.notifyUser(
                user.getId(),
                "WITHDRAWAL_REVIEW",
                "Withdrawal approved",
                "Your withdrawal request has been approved."
        );

        return WithdrawalResponseDTO.builder()
                .id(withdrawal.getId())
                .userId(user.getId())
                .amount(withdrawal.getAmount())
                .status(withdrawal.getStatus())
                .createdAt(withdrawal.getCreatedAt())
                .build();
    }

    @Override
    @Transactional
    public WithdrawalResponseDTO rejectWithdrawal(Long withdrawalId, String note) {
        Withdrawal withdrawal = withdrawalRepository.findById(withdrawalId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Withdrawal not found: " + withdrawalId));

        if (withdrawal.getStatus() != WithdrawalStatus.PENDING) {
            throw new IllegalStateException("Withdrawal is not PENDING");
        }

        withdrawal.setStatus(WithdrawalStatus.REJECTED);
        withdrawal.setReviewNote(note);
        withdrawal.setReviewedAt(LocalDateTime.now());
        withdrawalRepository.save(withdrawal);

        User user = withdrawal.getUser();

        log.info(
                "WITHDRAWAL_REJECTED withdrawalId={} userId={} reason={}",
                withdrawalId,
                user.getId(),
                note
        );

        String msg = "Your withdrawal request was rejected.";
        if (note != null && !note.isBlank()) msg += " " + note;

        webSocketNotificationService.notifyUser(
                user.getId(),
                "WITHDRAWAL_REVIEW",
                "Withdrawal rejected",
                msg
        );

        return WithdrawalResponseDTO.builder()
                .id(withdrawal.getId())
                .userId(user.getId())
                .amount(withdrawal.getAmount())
                .status(withdrawal.getStatus())
                .createdAt(withdrawal.getCreatedAt())
                .build();
    }
}