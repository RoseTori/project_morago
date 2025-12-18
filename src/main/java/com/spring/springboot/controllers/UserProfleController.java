package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.UserProfileRequestDTO;
import com.spring.springboot.dto.updates.UserProfileRequestUpdateDTO;
import com.spring.springboot.dto.responses.UserProfileResponseDTO;
import com.spring.springboot.mappers.UserProfileMapper;
import com.spring.springboot.models.User;
import com.spring.springboot.models.UserProfile;
import com.spring.springboot.services.interfaces.UserProfileService;
import com.spring.springboot.services.interfaces.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/api/profiles/user")
@RequiredArgsConstructor
public class UserProfleController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private UserProfileMapper userProfileMapper;
    private UserService userService;
    private UserProfileService userProfileService;

    @Operation(
            summary = "Create a new client/general user profile",
            description = "Creates a new profile associated with a specific user ID. Restricted to Administrators or the user themselves (if they have the CLIENT role). Access: CLIENT, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Profile successfully created.",
                    content = @Content(schema = @Schema(implementation = UserProfileResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be CLIENT or ADMINISTRATOR, and if CLIENT, must match the userId."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR') or (hasRole('CLIENT') and authentication.principal.id == #userId)")
    @PostMapping(path = "/user/{userId}")
    public ResponseEntity<UserProfileResponseDTO> create(@RequestBody UserProfileRequestDTO userProfile,
                                                         @PathVariable Long userId) {

        User user = userService.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found"));

        UserProfile profile = userProfileMapper.toEntity(userProfile);

        UserProfile savedProfile = userProfileService.save(profile);

        user.setUserProfile(savedProfile);
        User linkedUser = userService.save(user);

        UserProfileResponseDTO responseDTO = userProfileMapper.toResponseDTO(linkedUser.getUserProfile());

        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }


    @Operation(
            summary = "Get client/general user profile by ID",
            description = "Retrieves a specific user profile by its ID (which is also the user's ID). Accessible to all authenticated users. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Profile successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = UserProfileResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Profile not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping(path = "/{id}")
    public ResponseEntity<UserProfileResponseDTO> read(@PathVariable("id") Long id) {
        Optional<UserProfile> foundProfile = userProfileService.findOne(id);

        return foundProfile.map(UserProfile -> {
            UserProfileResponseDTO userProfileResponseDTO = userProfileMapper.toResponseDTO(foundProfile.get());
            return new ResponseEntity<>(userProfileResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @Operation(
            summary = "Update an existing client/general user profile",
            description = "Updates the full details of an existing user profile. Restricted to the profile owner or an Administrator. Access: CLIENT, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Profile successfully updated.",
                    content = @Content(schema = @Schema(implementation = UserProfileResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Profile not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be the CLIENT (owner) or ADMINISTRATOR."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR') or (hasRole('CLIENT') and authentication.principal.id == #id)")
    @PutMapping(path = "/{id}")
    public ResponseEntity<UserProfileResponseDTO>  update(@PathVariable("id") Long id, @RequestBody UserProfileRequestUpdateDTO profileDTO) {
        if(!userProfileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        profileDTO.setId(id);

        UserProfile incomingProfile =  userProfileMapper.toEntity(profileDTO);
        UserProfile updatedProfile = userProfileService.save(incomingProfile);

        return new ResponseEntity<>(
                userProfileMapper.toResponseDTO(updatedProfile),
                HttpStatus.OK);
    }

    @Operation(
            summary = "Delete a user profile",
            description = "Permanently deletes a client/general user profile by ID. Restricted to Administrators. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Profile successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Profile not found for the given ID (returns 204 commonly)."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity delete(@PathVariable("id") Long id) {
        if(!userProfileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        userProfileService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
