package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.CallRequestDTO;
import com.spring.springboot.dto.responses.CallResponseDTO;
import com.spring.springboot.dto.updates.CallStatusUpdateDTO;
import com.spring.springboot.mappers.CallMapper;
import com.spring.springboot.models.Call;
import com.spring.springboot.repositories.CallRepository;
import com.spring.springboot.services.interfaces.CallService;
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

@RestController
@RequestMapping("/api/calls")
@RequiredArgsConstructor
public class CallController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final CallService callService;
    private final CallMapper callMapper;

    @Operation(
            summary = "Initiate a new call",
            description = "Creates a new call between translator and a caller. Requires caller and translator IDs.",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Call successfully created. Status: CREATED.",
                    content = @Content(schema = @Schema(implementation = CallResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Caller or Translator not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden"
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @PostMapping
    public ResponseEntity<CallResponseDTO> createCall(@RequestBody CallRequestDTO request) {
        Call call = callService.createCall(request);
        CallResponseDTO callResponse = callMapper.toResponseDTO(call);
        return new ResponseEntity<>(callResponse, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Update call status",
            description = "Transitions the call status. This triggers billing/fund transfer if status is ENDED.",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Call status successfully updated.",
                    content = @Content(schema = @Schema(implementation = CallResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid Call Transition (e.g., trying to go from ENDED to ACTIVE)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Call not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User lacks the necessary role or authority."
            )
    })
    @PreAuthorize("hasRole('ADMIN') or @callRepository.isParticipant(#callId, authentication.principal.id)")
    @PatchMapping("/{id}")
    public ResponseEntity<CallResponseDTO> updateStatus(
            @PathVariable Long id,
            @RequestBody CallStatusUpdateDTO updateDTO) {

        Call call = callService.updateCallStatus(id, updateDTO);
        CallResponseDTO callResponse = callMapper.toResponseDTO(call);
        return new ResponseEntity<>(callResponse, HttpStatus.OK);
    }

    @Operation(
            summary = "Get call details by ID",
            description = "Retrieves the full details of a call, including status and duration",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Call successfully retrieved",
                    content = @Content(schema = @Schema(implementation = CallResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Call not found"
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping("/{id}")
    public ResponseEntity<CallResponseDTO> getCall(@PathVariable Long id) {
        Call call = callService.findOne(id);
        CallResponseDTO callResponse = callMapper.toResponseDTO(call);
        return new ResponseEntity<>(callResponse, HttpStatus.OK);
    }


    @Operation(
            summary = "Delete call record",
            description = "Permanently deletes a call record. Should only be used for cleanup.",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Call successfully deleted."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Call not found"
            ),
            @ApiResponse(
               responseCode = "403",
               description = "Forbidden. User must have ADMIN role"
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCall(@PathVariable Long id) {
        callService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
