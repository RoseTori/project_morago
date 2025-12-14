package com.spring.springboot.services;

import com.spring.springboot.config.JwtService;
import com.spring.springboot.dto.requests.LoginRequest;
import com.spring.springboot.dto.requests.RegisterRequest;
import com.spring.springboot.dto.requests.RefreshTokenRequest;
import com.spring.springboot.dto.responses.AuthResponse;
import com.spring.springboot.models.RefreshToken;
import com.spring.springboot.models.Role;
import com.spring.springboot.models.User;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.services.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserService userService;           // <--- add
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    /**
     * Registration:
     * - validates email uniqueness & basic password rule
     * - prevents self-registration as ADMINISTRATOR
     * - defaults role to CLIENT if not provided or invalid
     * - issues access & refresh tokens and persists refresh token
     */
    public AuthResponse register(RegisterRequest request) {

        // Email uniqueness
        userRepository.findByEmail(request.getEmail())
                .ifPresent(u -> {
                    throw new RuntimeException("Email already in use");
                });

        // Basic password rule
        if (request.getPassword() == null || request.getPassword().length() < 8) {
            throw new RuntimeException("Password must be at least 8 characters");
        }

        // Role handling: block ADMINISTRATOR, default to CLIENT
        Role requestedRole = Role.valueOf(request.getRole());
        Role effectiveRole;

        if (requestedRole == Role.ADMINISTRATOR) {
            throw new RuntimeException("Self-registration as ADMINISTRATOR is not allowed");
        } else {
            effectiveRole = Role.CLIENT;
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(effectiveRole)
                .isActive(true)
                .isDebtor(false)
                .balance(BigDecimal.valueOf(0.0))
                .ratings(0.0)
                .totalRatings(0)
                .build();

        // go through service (sets createdAt etc, if you keep that logic)
        userService.save(user);

        String accessToken = jwtService.generateAccessToken(
                Map.of("role", user.getRole().name()),
                user.getEmail()
        );

        String rawRefreshToken = jwtService.generateRefreshToken(user.getEmail());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user, rawRefreshToken);

        return new AuthResponse(accessToken, refreshToken.getToken());
    }

    /**
     * Login:
     * - authenticates credentials
     * - rejects blocked / inactive users (isActive = false)
     * - rotates refresh tokens (revokes previous tokens for this user)
     * - issues new access & refresh token pair
     */
    public AuthResponse login(LoginRequest request) {

        // Credential check via AuthenticationManager
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
        } catch (BadCredentialsException ex) {
            throw new BadCredentialsException("Bad credentials");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Bad credentials"));

        // Account status check
        if (Boolean.FALSE.equals(user.getIsActive())) {
            throw new RuntimeException("Account is blocked");
        }

        // Rotate existing refresh tokens for this user
        refreshTokenService.revokeAllUserTokens(user);

        String accessToken = jwtService.generateAccessToken(
                Map.of("role", user.getRole().name()),
                user.getEmail()
        );

        String rawRefreshToken = jwtService.generateRefreshToken(user.getEmail());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user, rawRefreshToken);

        return new AuthResponse(accessToken, refreshToken.getToken());
    }

    /**
     * Refresh:
     * - validates that the refresh token exists, is not revoked, and not expired
     * - marks old token revoked and issues a new one (rotation)
     * - respects account status (blocked users cannot get new tokens)
     */
    public AuthResponse refresh(RefreshTokenRequest request) {

        String incomingToken = request.getRefreshToken();

        RefreshToken rotated = refreshTokenService.validateAndRotate(incomingToken);
        User user = rotated.getUser();

        if (Boolean.FALSE.equals(user.getIsActive())) {
            throw new RuntimeException("Account is blocked");
        }

        String accessToken = jwtService.generateAccessToken(
                Map.of("role", user.getRole().name()),
                user.getEmail()
        );

        return new AuthResponse(accessToken, rotated.getToken());
    }
}