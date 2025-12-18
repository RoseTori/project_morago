package com.spring.springboot.controllers;

import com.spring.springboot.dto.filters.DebtorFilterDTO;
import com.spring.springboot.dto.patches.DebtorRequestPatchDTO;
import com.spring.springboot.dto.requests.DebtorRequestDTO;
import com.spring.springboot.dto.responses.DebtorResponseDTO;
import com.spring.springboot.dto.updates.DebtorRequestUpdateDTO;
import com.spring.springboot.mappers.DebtorMapper;
import com.spring.springboot.models.Debtor;
import com.spring.springboot.services.interfaces.DebtorService;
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
@RequiredArgsConstructor
@RequestMapping("/api/debtors")
public class DebtorController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final DebtorService debtorService;
    private final DebtorMapper debtorMapper;


    @Operation(
            summary = "Create a new debtor record",
            description = "Creates a new record for a user who owes money to the platform. Requires the user ID. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Debtor record successfully created.",
                    content = @Content(schema = @Schema(implementation = DebtorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request or user ID missing."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PostMapping(path = "/")
    public ResponseEntity<DebtorResponseDTO> create(
            @RequestBody DebtorRequestDTO requestDTO) {

        Debtor debtor =  debtorMapper.toEntity(requestDTO);
        Debtor savedDebtor = debtorService.save(debtor, requestDTO.getUserId());

        DebtorResponseDTO responseDTO = debtorMapper.toResponseDTO(savedDebtor);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }


    @Operation(
            summary = "List all debtor records (with filters)",
            description = "Retrieves a paginated list of debtors. Filtering by status, user ID, and date range is available. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list.",
                    content = @Content(schema = @Schema(implementation = DebtorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasAnyRole('ADMINISTRATOR')")
    @GetMapping(path = "/")
    public ResponseEntity<Page<DebtorResponseDTO>> listAllDebtors(
            @RequestParam(required = false) Boolean isPaid,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDate,
            Pageable pageable) {

        DebtorFilterDTO filters = DebtorFilterDTO.builder()
                .isPaid(isPaid)
                .userId(userId)
                .fromDate(fromDate)
                .toDate(toDate)
                .build();
        Page<DebtorResponseDTO> debtorDTO = debtorService.findAll(filters, pageable);

        return new ResponseEntity<>(debtorDTO, HttpStatus.OK);
    }

    @Operation(
            summary = "Get debtor record by ID",
            description = "Retrieves a specific debtor record by its unique ID. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Debtor record successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = DebtorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Debtor record not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User cannot view this record."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping(path = "/{id}")
    public ResponseEntity<DebtorResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Debtor> foundDebtor = debtorService.findOne(id);

        return foundDebtor.map(debtor -> {
            DebtorResponseDTO responseDTO = debtorMapper.toResponseDTO(debtor);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @Operation(
            summary = "Update an existing debtor record",
            description = "Replaces the entire debtor record with the new data. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Debtor record successfully updated.",
                    content = @Content(schema = @Schema(implementation = DebtorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Debtor record not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PutMapping(path = "/{id}")
    public ResponseEntity<DebtorResponseDTO> update(@PathVariable("id") Long id ,@RequestBody DebtorRequestUpdateDTO debtorDTO) {
        if(!debtorService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        debtorDTO.setId(id);

        Debtor incomingDebtor = debtorMapper.toEntity(debtorDTO);
        Debtor savedDebtor = debtorService.save(incomingDebtor);

        return new ResponseEntity<>(debtorMapper.toResponseDTO(savedDebtor), HttpStatus.OK);
    }

    @Operation(
            summary = "Partially update a debtor record",
            description = "Applies a partial update (patch) to fields in the debtor record. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Debtor record successfully patched.",
                    content = @Content(schema = @Schema(implementation = DebtorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Debtor record not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasAnyRole('ADMINISTRATOR')")
    @PatchMapping(path = "/{id}")
    public ResponseEntity<DebtorResponseDTO> patchUpdate(@PathVariable("id") Long id, @RequestBody DebtorRequestPatchDTO patchDTO) {
        if (!debtorService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Debtor updatedDebtor = debtorService.patchUpdateDebtor(id, patchDTO);

        return new ResponseEntity<>(debtorMapper.toResponseDTO(updatedDebtor), HttpStatus.OK);
    }

    @Operation(
            summary = "Delete a debtor record",
            description = "Permanently deletes a debtor record by ID. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Debtor record successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Debtor record not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasAnyRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if(!debtorService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        debtorService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
