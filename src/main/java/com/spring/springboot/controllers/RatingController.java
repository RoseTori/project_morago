package com.spring.springboot.controllers;

import com.spring.springboot.dto.filters.RatingFilterDTO;
import com.spring.springboot.dto.requests.RatingRequestDTO;
import com.spring.springboot.dto.responses.RatingResponseDTO;
import com.spring.springboot.dto.updates.RatingRequestUpdateDTO;
import com.spring.springboot.mappers.RatingMapper;
import com.spring.springboot.models.Rating;
import com.spring.springboot.services.interfaces.RatingService;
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

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final RatingService ratingService;
    private final RatingMapper ratingMapper;

    @Operation(
            summary = "Create a new rating",
            description = "Creates a new rating record for a user or service. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Rating successfully created.",
                    content = @Content(schema = @Schema(implementation = RatingResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request or validation error."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be an authorized participant."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT','INTERPRETER','ADMINISTRATOR')")
    @PostMapping(path = "/")
    public ResponseEntity<RatingResponseDTO> create(@RequestBody RatingRequestDTO requestDTO) {

        Rating rating = ratingMapper.toEntity(requestDTO);
        Rating savedRating = ratingService.save(rating, requestDTO.getRaterId(), requestDTO.getRatedId());

        RatingResponseDTO responseDTO = ratingMapper.toResponseDTO(savedRating);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(
            summary = "List ratings (with filters)",
            description = "Retrieves a paginated list of rating records, filterable by criteria like rating value, user ID, and date range. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list.",
                    content = @Content(schema = @Schema(implementation = RatingResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT','INTERPRETER','ADMINISTRATOR')")
    @GetMapping(path = "/")
    public ResponseEntity<Page<RatingResponseDTO>> listRatings(
            @RequestParam(required = false) Long raterId,
            @RequestParam(required = false) Long ratedId,
            @RequestParam(required = false) BigDecimal minGrade,
            @RequestParam(required = false) BigDecimal maxGrade,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDate,
            Pageable pageable) {

        RatingFilterDTO filters = RatingFilterDTO.builder()
                .raterId(raterId)
                .ratedId(ratedId)
                .minGrade(minGrade)
                .maxGrade(maxGrade)
                .fromDate(fromDate)
                .toDate(toDate)
                .build();

        Page<RatingResponseDTO> responseDTO = ratingService.findAll(filters, pageable);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Operation(
            summary = "Get rating by ID",
            description = "Retrieves a specific rating record by its unique ID. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Rating successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = RatingResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Rating not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT','INTERPRETER','ADMINISTRATOR')")
    @GetMapping(path = "/{id}")
    public ResponseEntity<RatingResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Rating> foundRating = ratingService.findOne(id);

        return foundRating.map(rating -> {
            RatingResponseDTO responseDTO = ratingMapper.toResponseDTO(rating);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(
            summary = "Update an existing rating record",
            description = "Updates the details of an existing rating. Reserved for administrative corrections. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Rating successfully updated.",
                    content = @Content(schema = @Schema(implementation = RatingResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Rating not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PutMapping(path = "/{id}")
    public ResponseEntity<RatingResponseDTO> update(
            @PathVariable("id") Long id,
            @RequestBody RatingRequestUpdateDTO ratingDTO) {

        if (!ratingService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        ratingDTO.setId(id);

        Rating incomingRating = ratingMapper.toEntity(ratingDTO);
        Rating savedRating = ratingService.save(incomingRating);

        return new ResponseEntity<>(ratingMapper.toResponseDTO(savedRating), HttpStatus.OK);
    }

    @Operation(
            summary = "Delete a rating record",
            description = "Permanently deletes a rating record by ID. Reserved for administrative actions. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Rating successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Rating not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!ratingService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        ratingService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}