package com.spring.springboot.controllers;

import com.spring.springboot.dto.filters.UserFilterDTO;
import com.spring.springboot.dto.patches.TranslatorProfilePatchDTO;
import com.spring.springboot.dto.patches.UserProfilePatchDTO;
import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.dto.updates.UserRequestUpdateDTO;
import com.spring.springboot.mappers.UserMapper;
import com.spring.springboot.models.Role;
import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.User;
import com.spring.springboot.models.UserProfile;
import com.spring.springboot.services.interfaces.TranslatorProfileService;
import com.spring.springboot.services.interfaces.UserProfileService;
import com.spring.springboot.services.interfaces.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final UserService userService;
    private final UserMapper userMapper;
    private final TranslatorProfileService translatorProfileService;
    private final UserProfileService userProfileService;


    @Operation(
            summary = "Register a new user",
            description = "Creates a new user account. Typically public access for registration."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "User successfully created.",
                    content = @Content(schema = @Schema(implementation = UserResponeDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request (e.g., phone number already exists)."
            )
    })
    @PostMapping
    public ResponseEntity<UserResponeDTO> createUser(
            @Valid @RequestBody UserRequestDTO dto
    ) {
        User user = userService.createUser(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userMapper.toResponseDTO(user));
    }

    @Operation(
            summary = "List all users (with filters)",
            description = "Retrieves a paginated list of all user records, filterable by role, registration date, etc. Restricted to Administrators. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list.",
                    content = @Content(schema = @Schema(implementation = UserResponeDTO.class))
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @GetMapping(path = "/")
    public ResponseEntity<Page<UserResponeDTO>> listAllUsers(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) Role role,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(required = false) Boolean isDebtor,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDate,
            Pageable pageable)
    {
        UserFilterDTO filters = UserFilterDTO.builder()
                .id(id)
                .role(role)
                .isActive(isActive)
                .isDebtor(isDebtor)
                .fromDate(fromDate)
                .toDate(toDate)
                .build();

        Page<UserResponeDTO> response = userService.findAllFilter(filters, pageable);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(
            summary = "Get user by ID",
            description = "Retrieves a specific user record by ID. Accessible by the user themselves or an Administrator. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "User successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = UserResponeDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be the account owner or ADMINISTRATOR."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR') or authentication.principal.id == #id")
    @GetMapping(path = "/{id}")
    public ResponseEntity<UserResponeDTO> readUser(@PathVariable("id") Long id) {
        Optional<User> foundUser = userService.findOne(id);
        return foundUser.map(user -> {
            UserResponeDTO userResponeDTO = userMapper.toResponseDTO(user);
            return new ResponseEntity<>(userResponeDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));

    }

    @Operation(
            summary = "Update an existing user (full replacement)",
            description = "Updates the full details of an existing user. Restricted to the user themselves or an Administrator. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "User successfully updated.",
                    content = @Content(schema = @Schema(implementation = UserResponeDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be the account owner or ADMINISTRATOR."
            )
    })

    @PreAuthorize("hasRole('ADMINISTRATOR') or authentication.principal.id == #id")
    @PutMapping(path = "/{id}")
    public ResponseEntity<UserResponeDTO> fullUpdateUser(@PathVariable("id") Long id, @RequestBody UserRequestUpdateDTO userDTO) {

        if(!userService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        userDTO.setId(id);

        User user = userMapper.toEntity(userDTO);
        User savedUser = userService.save(user);

        return new ResponseEntity<>(
                userMapper.toResponseDTO(savedUser),
                HttpStatus.OK);
    }

    @Operation(
            summary = "Delete a user",
            description = "Permanently deletes a user account by ID. Restricted to Administrators. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "User successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found for the given ID (returns 204 commonly)."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity deleteUser(@PathVariable("id") Long id) {

        if(!userService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        userService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Operation(
            summary = "Link a translator profile to a user",
            description = "Links an existing translator profile to a user account. Restricted to the user themselves or an Administrator. Access: INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Profile successfully linked.",
                    content = @Content(schema = @Schema(implementation = UserResponeDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User or Translator Profile not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be the account owner or ADMINISTRATOR."
            )
    })

    @PreAuthorize("hasRole('ADMINISTRATOR') or (hasRole('INTERPRETER') and authentication.principal.id == #userId)")
    @PatchMapping(path = "/{userId}/translator-profile")
    public ResponseEntity<UserResponeDTO> linkTranslatorProfile(
            @PathVariable("userId") Long userId,
            @RequestBody TranslatorProfilePatchDTO request) {

        Long profileId = request.getTranslatorProfileId();

        TranslatorProfile profile = translatorProfileService.findOne(profileId)
                .orElseThrow(() -> new NoSuchElementException("Translator Profile not found"));

        User updatedUser = userService.linkTranslatorProfile(userId, profile);

        return new ResponseEntity<>(
                userMapper.toResponseDTO(updatedUser),
                HttpStatus.OK);
    }

    @Operation(
            summary = "Link a user profile to a user",
            description = "Links an existing client/general user profile to a user account. Restricted to the user themselves or an Administrator. Access: CLIENT, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Profile successfully linked.",
                    content = @Content(schema = @Schema(implementation = UserResponeDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User or User Profile not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be the account owner or ADMINISTRATOR."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR') or (hasRole('CLIENT') and authentication.principal.id == #userId)")
    @PatchMapping(path = "/{userId}/user-profile")
    public ResponseEntity<UserResponeDTO> linkUserProfile(
            @PathVariable("userId") Long userId,
            @RequestBody UserProfilePatchDTO request) {

        Long profileId = request.getUserProfileId();

        UserProfile profile = userProfileService.findOne(profileId)
                .orElseThrow(() -> new NoSuchElementException("User Profile not found"));

        User updatedUser = userService.linkUserProfile(userId, profile);

        return new ResponseEntity<>(
                userMapper.toResponseDTO(updatedUser),
                HttpStatus.OK);
    }
}
