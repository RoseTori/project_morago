package com.spring.springboot.controllers;

import com.spring.springboot.dto.responses.TranslatorVerificationResponseDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.services.interfaces.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class AdminController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final AdminService adminService;


    @Operation(
            summary = "Block a user account",
            description = "Blocks a user account, preventing further login or activity. Restricted to Administrator.",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "User successfully blocked.",
                    content = @Content(schema = @Schema(implementation = UserResponeDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PatchMapping("/users/{userId}/block")
    public ResponseEntity<UserResponeDTO> blockUser(@PathVariable Long userId) {
        return ResponseEntity.ok(adminService.blockUser(userId));
    }

    @Operation(
            summary = "Reactivate a blocked user account",
            description = "Reactivates a user account, allowing login and normal activity. Restricted to Administrator.",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "User successfully reactivated.",
                    content = @Content(schema = @Schema(implementation = UserResponeDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PatchMapping("/users/{userId}/reactivate")
    public ResponseEntity<UserResponeDTO> reactivateUser(@PathVariable Long userId) {
        return ResponseEntity.ok(adminService.reactivateUser(userId));
    }

    @Operation(
            summary = "Approve a translator profile",
            description = "Approves a translator's verification request, marking them as verified/active. Restricted to Administrator.",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Translator successfully approved.",
                    content = @Content(schema = @Schema(implementation = TranslatorVerificationResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Translator Profile not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PatchMapping("/translators/{translatorProfileId}/approve")
    public ResponseEntity<TranslatorVerificationResponseDTO> approveTranslator(
            @PathVariable Long translatorProfileId,
            @RequestParam(required = false) String note) {

        return ResponseEntity.ok(
                adminService.approveTranslator(translatorProfileId, note)
        );
    }

    @Operation(
            summary = "Reject a translator profile",
            description = "Rejects a translator's verification request, requiring a note for the reason. Restricted to Administrator.",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Translator successfully rejected.",
                    content = @Content(schema = @Schema(implementation = TranslatorVerificationResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Translator Profile not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PatchMapping("/translators/{translatorProfileId}/reject")
    public ResponseEntity<TranslatorVerificationResponseDTO> rejectTranslator(
            @PathVariable Long translatorProfileId,
            @RequestParam String note) {

        return ResponseEntity.ok(
                adminService.rejectTranslator(translatorProfileId, note)
        );
    }

    @Operation(
            summary = "Approve a withdrawal request",
            description = "Approves and processes a pending withdrawal request. Restricted to Administrator.",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Withdrawal successfully approved.",
                    content = @Content(schema = @Schema(implementation = WithdrawalResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Withdrawal not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PatchMapping("/withdrawals/{withdrawalId}/approve")
    public ResponseEntity<WithdrawalResponseDTO> approveWithdrawal(
            @PathVariable Long withdrawalId,
            @RequestParam(required = false) String note) {

        return ResponseEntity.ok(
                adminService.approveWithdrawal(withdrawalId, note)
        );
    }

    @Operation(
            summary = "Reject a withdrawal request",
            description = "Rejects a pending withdrawal request, requiring a note for the reason. Restricted to Administrator.",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Withdrawal successfully rejected.",
                    content = @Content(schema = @Schema(implementation = WithdrawalResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Withdrawal not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PatchMapping("/withdrawals/{withdrawalId}/reject")
    public ResponseEntity<WithdrawalResponseDTO> rejectWithdrawal(
            @PathVariable Long withdrawalId,
            @RequestParam String note) {

        return ResponseEntity.ok(
                adminService.rejectWithdrawal(withdrawalId, note)
        );
    }
}