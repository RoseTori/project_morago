package com.spring.springboot.controllers;

import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.models.Role;
import com.spring.springboot.models.User;
import com.spring.springboot.services.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMINISTRATOR')") // all endpoints in this controller require ADMIN
public class AdminController {

    private final UserService userService;

    /**
     * List users with pagination.
     * Example requests:
     * GET /api/admin/users?page=0&size=5
     * GET /api/admin/users?page=0&size=5&sort=email,asc
     */
    @GetMapping("/users")
    public ResponseEntity<Page<UserResponeDTO>> listUsers(
            @ParameterObject
            @PageableDefault(sort = "id") Pageable pageable
    ) {
        Page<UserResponeDTO> users = userService.findAll(pageable);
        return ResponseEntity.ok(users);
    }

    /**
     * Get single user by id
     */
    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponeDTO> getUserById(@PathVariable Long id) {
        return userService.findOne(id)
                .map(user -> ResponseEntity.ok(
                        UserResponeDTO.builder()
                                .id(user.getId())
                                .email(user.getEmail())
                                .phone(user.getPhone())
                                .password(user.getPassword())
                                .firstName(user.getFirstName())
                                .lastName(user.getLastName())
                                .balance(user.getBalance())
                                .ratings(user.getRatings())
                                .totalRatings(user.getTotalRatings())
                                .isActive(user.getIsActive())
                                .isDebtor(user.getIsDebtor())
                                .build()
                ))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Change user role (CLIENT / INTERPRETER / ADMINISTRATOR)
     * Example: PATCH /api/admin/users/3/role?role=CLIENT
     */
    @PatchMapping("/users/{id}/role")
    public ResponseEntity<Void> changeUserRole(
            @PathVariable Long id,
            @RequestParam Role role
    ) {
        User user = userService.findOne(id)
                .orElseThrow(() -> new NoSuchElementException("User not found"));
        user.setRole(role);
        userService.save(user);
        return ResponseEntity.noContent().build();
    }

    /**
     * Deactivate user account
     */
    @PatchMapping("/users/{id}/deactivate")
    public ResponseEntity<Void> deactivateUser(@PathVariable Long id) {
        User user = userService.findOne(id)
                .orElseThrow(() -> new NoSuchElementException("User not found"));
        user.setIsActive(false);
        userService.save(user);
        return ResponseEntity.noContent().build();
    }
}