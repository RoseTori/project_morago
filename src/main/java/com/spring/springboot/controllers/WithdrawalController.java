package com.spring.springboot.controllers;

import com.spring.springboot.dto.filters.WithdrawalFilterDTO;
import com.spring.springboot.dto.requests.WithdrawalRequestDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.dto.updates.WithdrawalRequestUpdateDTO;
import com.spring.springboot.mappers.WithdrawalMapper;
import com.spring.springboot.models.Withdrawal;
import com.spring.springboot.services.interfaces.WithdrawalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/withdrawals")
@RequiredArgsConstructor
public class WithdrawalController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final WithdrawalService withdrawalService;
    private final WithdrawalMapper withdrawalMapper;


    @Operation(
            summary = "Create a new withdrawal request",
            description = "Allows an Interpreter to submit a request to withdraw funds from their account. Access: INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Withdrawal request successfully created.",
                    content = @Content(schema = @Schema(implementation = WithdrawalResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request or insufficient funds."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be an INTERPRETER or ADMINISTRATOR."
            )
    })
    @PreAuthorize("hasAnyRole('INTERPRETER', 'ADMINISTRATOR')")
    @PostMapping(path = "/")
    public ResponseEntity<WithdrawalResponseDTO> create(@RequestBody WithdrawalRequestDTO requestDTO) {

        Withdrawal withdrawal = withdrawalMapper.toEntity(requestDTO);
        Withdrawal savedWithdrawal = withdrawalService.save(withdrawal, requestDTO.getUserId());

        WithdrawalResponseDTO responseDTO = withdrawalMapper.toResponseDTO(savedWithdrawal);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(
            summary = "List and filter withdrawal requests",
            description = "Retrieves a paginated list of withdrawal requests, filterable by status and date. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list.",
                    content = @Content(schema = @Schema(implementation = WithdrawalResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('INTERPRETER') or hasRole('ADMINISTRATOR')")
    @GetMapping(path = "/")
    public ResponseEntity<Page<WithdrawalResponseDTO>> listAllWithdrawals(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDate,
            @RequestParam(required = false) Long userId,
            Pageable pageable) {

        WithdrawalFilterDTO filters = WithdrawalFilterDTO.builder()
                .status(status)
                .fromDate(fromDate)
                .toDate(toDate)
                .userId(userId)
                .build();

        Page<WithdrawalResponseDTO> response = withdrawalService.findAll(filters, pageable);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(
            summary = "Get withdrawal request by ID",
            description = "Retrieves a specific withdrawal request. Restricted to the request owner or an Administrator. Access: INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Request successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = WithdrawalResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Request not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be the owner of the request or an ADMINISTRATOR."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR') or @withdrawalService.findOne(#id).get().getUser().getId() == authentication.principal.id")
    @GetMapping(path = "/{id}")
    public ResponseEntity<WithdrawalResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Withdrawal> foundWithdrawal = withdrawalService.findOne(id);

        return foundWithdrawal.map(withdrawal -> {
            WithdrawalResponseDTO responseDTO = withdrawalMapper.toResponseDTO(withdrawal);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(
            summary = "Update an existing withdrawal request",
            description = "Updates the details of an existing withdrawal (typically used by administrators to change status, etc.). Restricted to Administrators. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Withdrawal successfully updated.",
                    content = @Content(schema = @Schema(implementation = WithdrawalResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Withdrawal not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PutMapping(path = "/{id}")
    public ResponseEntity<WithdrawalResponseDTO> update(
            @PathVariable("id") Long id,
            @RequestBody WithdrawalRequestUpdateDTO withdrawalDTO) {

        if (!withdrawalService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        withdrawalDTO.setId(id);

        Withdrawal incomingWithdrawal = withdrawalMapper.toEntity(withdrawalDTO);
        Withdrawal savedWithdrawal = withdrawalService.save(incomingWithdrawal);

        return new ResponseEntity<>(withdrawalMapper.toResponseDTO(savedWithdrawal), HttpStatus.OK);
    }

    @Operation(
            summary = "Delete a withdrawal request",
            description = "Permanently deletes a withdrawal request by ID. Restricted to Administrators. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Withdrawal successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Withdrawal not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!withdrawalService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        withdrawalService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}