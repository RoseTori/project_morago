package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.TranslatorProfileRequestDTO;
import com.spring.springboot.dto.updates.TranslatorProfileRequestUpdateDTO;
import com.spring.springboot.dto.responses.TranslatorProfileResponseDTO;
import com.spring.springboot.mappers.TranslatorProfileMapper;
import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.User;
import com.spring.springboot.services.interfaces.TranslatorProfileService;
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
@RequestMapping("/api/profiles/translator")
@RequiredArgsConstructor
public class TranslatorProfileController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final TranslatorProfileService translatorProfileService;
    private final TranslatorProfileMapper translatorProfileMapper;
    private final UserService userService;


    @Operation(
            summary = "Create a new translator profile",
            description = "Creates a new profile associated with a specific user ID. Restricted to Administrators or the user themselves (if they have the INTERPRETER role). Access: INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Profile successfully created.",
                    content = @Content(schema = @Schema(implementation = TranslatorProfileResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be INTERPRETER or ADMINISTRATOR, and if INTERPRETER, must match the userId."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR') or (hasRole('INTERPRETER') and authentication.principal.id == #userId)")
    @PostMapping(path = "/user/{userId}")
    public ResponseEntity<TranslatorProfileResponseDTO> create(@RequestBody TranslatorProfileRequestDTO translatorProfile,
                                                               @PathVariable Long userId) {

        User user = userService.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found"));

        TranslatorProfile profile = translatorProfileMapper.toEntity(translatorProfile);


        TranslatorProfile savedProfile = translatorProfileService.save(profile);

        user.setTranslatorProfile(savedProfile);
        User linkedUser = userService.save(user);

        TranslatorProfileResponseDTO responseDTO = translatorProfileMapper.toResponseDto(linkedUser.getTranslatorProfile());

        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Get translator profile by ID",
            description = "Retrieves a specific translator profile by its ID (which is also the user's ID). Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Profile successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = TranslatorProfileResponseDTO.class))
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
    public ResponseEntity<TranslatorProfileResponseDTO> read(@PathVariable("id") Long id) {
        Optional<TranslatorProfile> foundProfile = translatorProfileService.findOne(id);

        return foundProfile.map(profile -> {
            TranslatorProfileResponseDTO translatorProfileResponseDTO = translatorProfileMapper.toResponseDto(profile);
            return new ResponseEntity<>(translatorProfileResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(
            summary = "Get translator profile by ID",
            description = "Retrieves a specific translator profile by its ID (which is also the user's ID). Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Profile successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = TranslatorProfileResponseDTO.class))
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
    @PutMapping(path = "/{id}")
    public ResponseEntity<TranslatorProfileResponseDTO>  update(@PathVariable("id") Long id, @RequestBody TranslatorProfileRequestUpdateDTO profileDTO) {
        if(!translatorProfileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        profileDTO.setId(id);

        TranslatorProfile incomingProfile =  translatorProfileMapper.toEntity(profileDTO);
        TranslatorProfile updatedProfile = translatorProfileService.save(incomingProfile);

        return new ResponseEntity<>(
                translatorProfileMapper.toResponseDto(updatedProfile),
                HttpStatus.OK);
    }

    @Operation(
            summary = "Get translator profile by ID",
            description = "Retrieves a specific translator profile by its ID (which is also the user's ID). Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Profile successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = TranslatorProfileResponseDTO.class))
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
    @DeleteMapping(path = "/{id}")
    public ResponseEntity delete(@PathVariable("id") Long id) {
        if(!translatorProfileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        translatorProfileService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
