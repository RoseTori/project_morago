package com.spring.springboot.controllers;

import com.spring.springboot.dto.filters.DepositFilterDTO;
import com.spring.springboot.dto.requests.DepositRequestDTO;
import com.spring.springboot.dto.responses.DepositResponseDTO;
import com.spring.springboot.dto.updates.DepositRequestUpdateDTO;
import com.spring.springboot.mappers.DepositMapper;
import com.spring.springboot.models.Deposit;
import com.spring.springboot.services.interfaces.DepositService;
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
import java.util.Optional;

@RestController
@RequestMapping("/api/deposits")
@RequiredArgsConstructor
public class DepositController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final DepositService depositService;
    private final DepositMapper depositMapper;


    @Operation(
            summary = "Initiate a new deposit",
            description = "Creates a new deposit record. The actual fund transfer logic is handled by the service. Access: CLIENT, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Deposit successfully created.",
                    content = @Content(schema = @Schema(implementation = DepositResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request body or validation error."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the CLIENT or ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('CLIENT') or hasRole('ADMINISTRATOR')")
    @PostMapping("/")
    public ResponseEntity<DepositResponseDTO> create(
            @Valid @RequestBody DepositRequestDTO requestDTO
    ) {
        Deposit deposit = depositMapper.toEntity(requestDTO);
        Deposit saved = depositService.save(deposit, requestDTO.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(depositMapper.toResponseDTO(saved));
    }
    @Operation(
            summary = "List all deposit records (with filters)",
            description = "Retrieves a paginated list of deposits. Filtering by status, user ID, and date range is available. Access: CLIENT, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list.",
                    content = @Content(schema = @Schema(implementation = DepositResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User cannot view this resource."
            )
    })
    @PreAuthorize("hasRole('CLIENT') or hasRole('ADMINISTRATOR')")
    @GetMapping(path = "/")
    public ResponseEntity<Page<DepositResponseDTO>> listAllDeposits(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDate,
            @RequestParam(required = false) Long userId,
            Pageable pageable) {

        DepositFilterDTO filters = DepositFilterDTO.builder()
                .status(status)
                .fromDate(fromDate)
                .toDate(toDate)
                .userId(userId)
                .build();

        Page<DepositResponseDTO> response = depositService.findAll(filters, pageable);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(
            summary = "Get deposit by ID",
            description = "Retrieves a specific deposit record by its ID. Access: CLIENT, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Deposit successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = DepositResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Deposit not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User does not have permission to view this record."
            )
    })
    @PreAuthorize("hasRole('CLIENT') or hasRole('ADMINISTRATOR')")
    @GetMapping(path = "/{id}")
    public ResponseEntity<DepositResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Deposit> foundDeposit = depositService.findOne(id);

        return foundDeposit.map(deposit -> {
            DepositResponseDTO responseDTO = depositMapper.toResponseDTO(deposit);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(
            summary = "Update an existing deposit record",
            description = "Updates the details of an existing deposit (e.g., status change). Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Deposit successfully updated.",
                    content = @Content(schema = @Schema(implementation = DepositResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Deposit not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PutMapping(path = "/{id}")
    public ResponseEntity<DepositResponseDTO> update(@PathVariable("id") Long id , @RequestBody DepositRequestUpdateDTO depositDTO) {
        if(!depositService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        depositDTO.setId(id);

        Deposit incomingDeposit = depositMapper.toEntity(depositDTO);
        Deposit savedDeposit = depositService.save(incomingDeposit);

        return new ResponseEntity<>(depositMapper.toResponseDTO(savedDeposit), HttpStatus.OK);
    }

    @Operation(
            summary = "Delete a deposit record",
            description = "Deletes a deposit record permanently by ID. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Deposit successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Deposit not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if(!depositService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        depositService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}