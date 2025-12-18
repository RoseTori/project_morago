package com.spring.springboot.controllers;

import com.spring.springboot.dto.patches.ThemeRequestPatchDTO;
import com.spring.springboot.dto.requests.ThemeRequestDTO;
import com.spring.springboot.dto.responses.ThemeResponseDTO;
import com.spring.springboot.dto.updates.ThemeRequestUpdateDTO;
import com.spring.springboot.mappers.ThemeMapper;
import com.spring.springboot.models.Theme;
import com.spring.springboot.services.interfaces.ThemeService;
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
@RequestMapping("/api/themes")
@RequiredArgsConstructor
public class ThemeController {
    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final ThemeService themeService;
    private final ThemeMapper themeMapper;


    @Operation(
            summary = "Create a new theme",
            description = "Adds a new theme to the system. This is a management action. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Theme successfully created.",
                    content = @Content(schema = @Schema(implementation = ThemeResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request or theme already exists."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PostMapping(path = "/")
    public ResponseEntity<ThemeResponseDTO> create(@RequestBody ThemeRequestDTO themeRequestDTO) {
        Theme theme =  themeMapper.toEntity(themeRequestDTO);
        Theme savedTheme = themeService.save(theme);
        ThemeResponseDTO responseDTO = themeMapper.toResponseDTO(savedTheme);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(
            summary = "List all themes",
            description = "Retrieves a paginated list of all available themes. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list.",
                    content = @Content(schema = @Schema(implementation = ThemeResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping(path = "/")
    public ResponseEntity<Page<ThemeResponseDTO>> listThemes(Pageable pageable) {
        Page<ThemeResponseDTO> themeDTO = themeService.findAll(pageable);
        return new ResponseEntity<>(themeDTO, HttpStatus.OK);
    }

    @Operation(
            summary = "Get theme by ID",
            description = "Retrieves a specific theme by its ID. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Theme successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = ThemeResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Theme not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping(path = "/{id}")
    public ResponseEntity<ThemeResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Theme> foundTheme =  themeService.findOne(id);

        return foundTheme.map(language -> {
            ThemeResponseDTO themeResponseDTO = themeMapper.toResponseDTO(language);
            return new ResponseEntity<>(themeResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(
            summary = "Update an existing theme (full replacement)",
            description = "Updates the full details of an existing theme. Administrative action. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Theme successfully updated.",
                    content = @Content(schema = @Schema(implementation = ThemeResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Theme not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PutMapping
    public ResponseEntity<ThemeResponseDTO> update(@PathVariable("id") Long id ,@RequestBody ThemeRequestUpdateDTO themeDTO) {
        if(themeService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        themeDTO.setId(id);
        Theme incomingTheme = themeMapper.toEntity(themeDTO);
        Theme savedTheme = themeService.save(incomingTheme);

        return new ResponseEntity<>(themeMapper.toResponseDTO(savedTheme), HttpStatus.OK);
    }


    @Operation(
            summary = "Patch an existing theme (partial update)",
            description = "Applies a partial update to an existing theme. Administrative action. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Theme successfully patched.",
                    content = @Content(schema = @Schema(implementation = ThemeResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Theme not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PatchMapping(path = "/{id}")
    public ResponseEntity<ThemeResponseDTO> patchUpdate(@PathVariable("id") Long id, @RequestBody ThemeRequestPatchDTO patchDTO) {
        if (!themeService.findOne(id).isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Theme updatedTheme = themeService.patchUpdateTheme(id, patchDTO);

        return new ResponseEntity<>(themeMapper.toResponseDTO(updatedTheme), HttpStatus.OK);
    }

    @Operation(
            summary = "Delete a theme",
            description = "Permanently deletes a theme by ID. Administrative action. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Theme successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Theme not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if(!themeService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        themeService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
