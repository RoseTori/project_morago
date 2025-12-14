package com.spring.springboot.config;

import com.spring.springboot.models.Role;
import com.spring.springboot.models.User;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {

    public User currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getPrincipal() == null) {
            throw new AccessDeniedException("Unauthorized");
        }

        Object principal = auth.getPrincipal();
        if (principal instanceof User user) {
            return user;
        }

        // In case another principal type is used
        throw new AccessDeniedException("Unauthorized");
    }

    public Long currentUserId() {
        return currentUser().getId();
    }

    public boolean isAdmin() {
        return currentUser().getRole() == Role.ADMINISTRATOR;
    }

    public void requireOwnerOrAdmin(Long ownerUserId) {
        if (ownerUserId == null) {
            throw new AccessDeniedException("Forbidden");
        }
        if (!isAdmin() && !ownerUserId.equals(currentUserId())) {
            throw new AccessDeniedException("You are not allowed to access this resource.");
        }
    }

    public Long effectiveUserId(Long requestedUserId) {
        // Admin can act for any userId; others can only act for themselves
        return isAdmin() ? requestedUserId : currentUserId();
    }
}