package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.FileRequestDTO;
import com.spring.springboot.dto.updates.FileRequestUpdateDTO;
import com.spring.springboot.dto.responses.FileResponseDTO;
import com.spring.springboot.mappers.FileMapper;
import com.spring.springboot.models.File;
import com.spring.springboot.services.interfaces.FileService;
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
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final FileService fileService;
    private final FileMapper fileMapper;

    @Operation(
            summary = "Upload a new file",
            description = "Saves a new file record associated with a user or entity. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "File successfully uploaded.",
                    content = @Content(schema = @Schema(implementation = FileResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request body."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @PostMapping(path = "/")
    public ResponseEntity<FileResponseDTO> save(@RequestBody FileRequestDTO fileRequestDTO) {
        File file = fileMapper.toEntity(fileRequestDTO);
        File savedFile = fileService.save(file);
        FileResponseDTO responseDTo = fileMapper.toResponseDTO(savedFile);
        return new ResponseEntity<>(responseDTo, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Upload a new file",
            description = "Saves a new file record associated with a user or entity. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "File successfully uploaded.",
                    content = @Content(schema = @Schema(implementation = FileResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request body."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping(path = "/")
    public ResponseEntity<Page<FileResponseDTO>> listFiles(Pageable pageable) {
        Page <FileResponseDTO> page = fileService.findAll(pageable);

        return new ResponseEntity<>(page, HttpStatus.OK);
    }

    @Operation(
            summary = "Get file by ID",
            description = "Retrieves a specific file's metadata by its ID. (Service layer should enforce ownership). Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "File successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = FileResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "File not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User is not the owner or an administrator."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping(path = "/{id}")
    public ResponseEntity<FileResponseDTO> read(@PathVariable("id") Long id) {
        Optional<File> foundFile = fileService.findOne(id);

        return foundFile.map(file -> {
            FileResponseDTO fileResponseDTO = fileMapper.toResponseDTO(file);
            return new ResponseEntity<>(fileResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(
            summary = "Update an existing file record",
            description = "Updates the metadata of an existing file. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "File successfully updated.",
                    content = @Content(schema = @Schema(implementation = FileResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "File not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PutMapping(path = "/{id}")
    public ResponseEntity<FileResponseDTO> update(@PathVariable("id") Long id, @RequestBody FileRequestUpdateDTO fileDTO) {
        if(!fileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        fileDTO.setId(id);
        File incomingFile = fileMapper.toEntity(fileDTO);
        File savedFile = fileService.save(incomingFile);

        return new ResponseEntity<>(fileMapper.toResponseDTO(savedFile), HttpStatus.OK);
    }
    @Operation(
            summary = "Delete a file record",
            description = "Deletes a file record permanently by ID. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "File successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "File not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
       if(!fileService.isExists(id)) {
           return new ResponseEntity<>(HttpStatus.NOT_FOUND);
       }
       fileService.delete(id);
       return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
