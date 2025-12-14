package com.spring.springboot.security;

import com.spring.springboot.models.User;
import com.spring.springboot.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service("authz")
@RequiredArgsConstructor
public class AuthorizationService {

    private final UserRepository userRepository;

    public boolean isAdmin() {
        User user = currentUser();
        return user.getRole() != null && user.getRole().name().equals("ADMINISTRATOR");
    }

    public Long currentUserId() {
        return currentUser().getId();
    }

    public String currentEmail() {
        return currentUser().getEmail();
    }

    /**
     * Returns the authenticated User (your entity implements UserDetails).
     * Falls back to DB lookup by email if principal is not a User.
     */
    public User currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || auth.getPrincipal() == null) {
            throw new AccessDeniedException("Unauthenticated");
        }

        Object principal = auth.getPrincipal();

        // Your JWT filter sets principal = userDetails (which is your User entity).
        if (principal instanceof User u) {
            if (u.getId() != null) {
                return u;
            }
            // Edge case: if the UserDetails instance is missing id, refresh from DB by email.
            if (u.getEmail() != null) {
                return userRepository.findByEmail(u.getEmail())
                        .orElseThrow(() -> new AccessDeniedException("User not found"));
            }
        }

        // Sometimes principal can be a Spring Security user or a String username
        String email = auth.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new AccessDeniedException("User not found"));
    }

    /**
     * Generic ownership helper: ownerId matches current user OR admin.
     * Useful for path variables like userId/raterId/recipientId, etc.
     */
    public boolean isOwnerOrAdmin(Long ownerId) {
        if (ownerId == null) return false;
        if (isAdmin()) return true;
        return ownerId.equals(currentUserId());
    }
}