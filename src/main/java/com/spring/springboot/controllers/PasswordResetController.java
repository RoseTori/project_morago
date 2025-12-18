package com.spring.springboot.controllers;

import com.spring.springboot.dto.patches.PasswordResetValidationDTO;
import com.spring.springboot.dto.requests.PasswordResetRequestDTO;
import com.spring.springboot.dto.responses.PasswordResetResponseDTO;
import com.spring.springboot.mappers.PasswordResetMapper;
import com.spring.springboot.models.PasswordReset;
import com.spring.springboot.services.interfaces.PasswordResetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/password-resets")
public class PasswordResetController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final PasswordResetService passwordResetService;
    private final PasswordResetMapper passwordResetMapper;


    @Operation(
            summary = "Initiate password reset process",
            description = "Sends a password reset code to the user's phone number."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Reset request successfully initiated and code sent.",
                    content = @Content(schema = @Schema(implementation = PasswordResetResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found for the provided phone number."
            )
    })
    @SecurityRequirements
    @PostMapping(path = "/")
    public ResponseEntity<PasswordResetResponseDTO> initiateReset(
            @RequestBody PasswordResetRequestDTO requestDTO) {

        PasswordReset savedRequest = passwordResetService.initiateReset(requestDTO.getPhone());

        PasswordResetResponseDTO responseDTO = passwordResetMapper.toResponseDTO(savedRequest);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }


    @Operation(
            summary = "Validate password reset code",
            description = "Verifies the reset code provided by the user against the stored request."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Code is valid.",
                    content = @Content(schema = @Schema(implementation = PasswordResetResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Phone or code combination not found, expired, or invalid."
            )
    })
    @SecurityRequirements
    @GetMapping(path = "/validate")
    public ResponseEntity<PasswordResetResponseDTO> validateCode(
            @RequestBody PasswordResetValidationDTO validationDTO) {

        Optional<PasswordReset> foundRequest = passwordResetService.findByPhoneAndResetCode(
                validationDTO.getPhone(),
                validationDTO.getResetCode()
        );

        return foundRequest.map(request -> {
            PasswordResetResponseDTO responseDTO = passwordResetMapper.toResponseDTO(request);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(
            summary = "Delete a password reset request",
            description = "Deletes a specific password reset request record by ID (Administrative action).",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Reset request successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if(!passwordResetService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        passwordResetService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
