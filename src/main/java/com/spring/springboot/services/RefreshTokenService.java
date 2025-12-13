package com.spring.springboot.services;

import com.spring.springboot.config.JwtService;
import com.spring.springboot.models.RefreshToken;
import com.spring.springboot.models.User;
import com.spring.springboot.repositories.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;

    /**
     * Creates and persists a refresh token entity for a user.
     */
    public RefreshToken createRefreshToken(User user, String rawToken) {
        Instant expiry = jwtService.extractExpiration(rawToken).toInstant();

        RefreshToken token = RefreshToken.builder()
                .token(rawToken)
                .user(user)
                .expiryDate(expiry)
                .revoked(false)
                .build();

        return refreshTokenRepository.save(token);
    }

    /**
     * Marks all refresh tokens for a user as revoked.
     */
    public void revokeAllUserTokens(User user) {
        List<RefreshToken> tokens = refreshTokenRepository.findByUser(user);
        if (tokens.isEmpty()) {
            return;
        }
        tokens.forEach(t -> t.setRevoked(true));
        refreshTokenRepository.saveAll(tokens);
    }

    /**
     * Validates a refresh token and rotates it:
     * - must exist
     * - must not be revoked
     * - must not be expired
     * Old token is marked revoked; a new one is issued and stored.
     */
    public RefreshToken validateAndRotate(String rawToken) {

        RefreshToken existing = refreshTokenRepository.findByToken(rawToken)
                .orElseThrow(() -> new RuntimeException("Refresh token not found"));

        if (existing.isRevoked()) {
            throw new RuntimeException("Refresh token already used or revoked");
        }

        if (existing.getExpiryDate().isBefore(Instant.now())) {
            existing.setRevoked(true);
            refreshTokenRepository.save(existing);
            throw new RuntimeException("Refresh token expired");
        }

        // Revoke old
        existing.setRevoked(true);
        refreshTokenRepository.save(existing);

        // Issue new
        String newRaw = jwtService.generateRefreshToken(existing.getUser().getEmail());
        Instant newExpiry = jwtService.extractExpiration(newRaw).toInstant();

        RefreshToken replacement = RefreshToken.builder()
                .token(newRaw)
                .user(existing.getUser())
                .expiryDate(newExpiry)
                .revoked(false)
                .build();

        return refreshTokenRepository.save(replacement);
    }
}