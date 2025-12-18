package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.TranslatorLanguageRequestDTO;
import com.spring.springboot.dto.responses.TranslatorLanguageResponseDTO;
import com.spring.springboot.mappers.TranslatorLanguageMapper;
import com.spring.springboot.models.TranslatorLanguage;
import com.spring.springboot.models.compositekeys.TranslatorLanguageId;
import com.spring.springboot.services.interfaces.TranslatorLanguageService;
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
@RequestMapping("/api/translator-languages")
@RequiredArgsConstructor
public class TranslatorLanguageController {
    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final TranslatorLanguageService translatorLanguageService;
    private final TranslatorLanguageMapper translatorLanguageMapper;


    @Operation(
            summary = "Create a new translator-language association",
            description = "Associates a specific language with a translator (e.g., an interpreter adding a new language to their profile). Access: INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Association successfully created.",
                    content = @Content(schema = @Schema(implementation = TranslatorLanguageResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request or association already exists."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be an INTERPRETER or ADMINISTRATOR."
            )
    })
    @PreAuthorize("hasAnyRole('INTERPRETER', 'ADMINISTRATOR')")
    @PostMapping
    public ResponseEntity<TranslatorLanguageResponseDTO> create(
            @RequestBody TranslatorLanguageRequestDTO requestDTO) {

        TranslatorLanguage entityToSave = translatorLanguageMapper.toEntity(requestDTO);
        TranslatorLanguage savedEntity = translatorLanguageService.save(entityToSave);

        TranslatorLanguageResponseDTO responseDTO = translatorLanguageMapper.toResponseDTO(savedEntity);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(
            summary = "List all translator-language associations",
            description = "Retrieves a paginated list of all active translator-language associations. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list.",
                    content = @Content(schema = @Schema(implementation = TranslatorLanguageResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping
    public ResponseEntity<Page<TranslatorLanguageResponseDTO>> list(Pageable pageable) {
        Page<TranslatorLanguageResponseDTO> page = translatorLanguageService.findAll(pageable);
        return new ResponseEntity<>(page, HttpStatus.OK);
    }


    @Operation(
            summary = "Get a specific translator-language association",
            description = "Retrieves a single association by its composite key (Translator ID and Language ID). Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Association successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = TranslatorLanguageResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Association not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping(path = "/{translatorId}/{languageId}")
    public ResponseEntity<TranslatorLanguageResponseDTO> read(
            @PathVariable("translatorId") Long translatorId,
            @PathVariable("languageId") Long languageId) {

        TranslatorLanguageId id = new TranslatorLanguageId();
        id.setTranslatorId(translatorId);
        id.setLanguageId(languageId);

        Optional<TranslatorLanguage> foundEntity = translatorLanguageService.findOne(id);

        return foundEntity.map(entity -> {
            TranslatorLanguageResponseDTO responseDTO = translatorLanguageMapper.toResponseDTO(entity);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(
            summary = "Delete a translator-language association",
            description = "Removes a specific language association from a translator's profile. Access: INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Association successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Association not found."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be the INTERPRETER or ADMINISTRATOR."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR') or (hasRole('INTERPRETER') and authentication.principal.id == #translatorId)")
    @DeleteMapping(path = "/{translatorId}/{languageId}")
    public ResponseEntity<Void> delete(
            @PathVariable("translatorId") Long translatorId,
            @PathVariable("languageId") Long languageId) {

        TranslatorLanguageId id = new TranslatorLanguageId();
        id.setTranslatorId(translatorId);
        id.setLanguageId(languageId);

        if (!translatorLanguageService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        translatorLanguageService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    }
