package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.LanguageRequestDTO;
import com.spring.springboot.dto.updates.LanguageRequestUpdateDTO;
import com.spring.springboot.dto.responses.LanguageResponseDTO;
import com.spring.springboot.mappers.LanguageMapper;
import com.spring.springboot.models.Language;
import com.spring.springboot.services.interfaces.LanguageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/languages")
@RequiredArgsConstructor
public class LanguageController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final LanguageService languageService;
    private final LanguageMapper languageMapper;

    @Operation(
            summary = "Create a new language",
            description = "Adds a new language to the system's available list (e.g., English, Spanish). Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Language successfully created.",
                    content = @Content(schema = @Schema(implementation = LanguageResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request or language already exists."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PostMapping
    public ResponseEntity<LanguageResponseDTO> create(@RequestBody LanguageRequestDTO languageDTO) {
        Language language = languageMapper.toEntity(languageDTO);
        Language savedLanguage = languageService.save(language);
        LanguageResponseDTO responseDTO = languageMapper.toResponseDTO(savedLanguage);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(
            summary = "List all languages",
            description = "Retrieves a paginated list of all supported languages. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list.",
                    content = @Content(schema = @Schema(implementation = LanguageResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping(path = "/")
    public ResponseEntity<Page<LanguageResponseDTO>> listLanguages(Pageable pageable) {
        Page <LanguageResponseDTO> responseDTO = languageService.findAll(pageable);

        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Operation(
            summary = "Get language by ID",
            description = "Retrieves a specific language by its ID. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Language successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = LanguageResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Language not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping(path = "/{id}")
    public ResponseEntity<LanguageResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Language> foundLanguage = languageService.findOne(id);

        return foundLanguage.map(language -> {
            LanguageResponseDTO languageResponseDTO = languageMapper.toResponseDTO(language);
            return new ResponseEntity<>(languageResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(
            summary = "Update an existing language",
            description = "Updates the details of an existing language. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Language successfully updated.",
                    content = @Content(schema = @Schema(implementation = LanguageResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Language not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PutMapping(path = "/{id}")
    public ResponseEntity<LanguageResponseDTO> update(@PathVariable("id") Long id, @RequestBody LanguageRequestUpdateDTO languageDTO) {
        if (!languageService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        languageDTO.setId(id);
        Language incomingLanguage = languageMapper.toEntity(languageDTO);
        Language updatedLanguage = languageService.save(incomingLanguage);

        return new ResponseEntity<>(
                languageMapper.toResponseDTO(updatedLanguage),
                HttpStatus.OK);
    }

    @Operation(
            summary = "Delete a language",
            description = "Permanently deletes a language by ID. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Language successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Language not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!languageService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        languageService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
