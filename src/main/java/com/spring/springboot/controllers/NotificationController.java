package com.spring.springboot.controllers;

import com.spring.springboot.dto.filters.NotificationFilterDTO;
import com.spring.springboot.dto.requests.NotificationRequestDTO;
import com.spring.springboot.dto.responses.NotificationResponseDTO;
import com.spring.springboot.dto.updates.NotificationRequestUpdateDTO;
import com.spring.springboot.mappers.NotificationMapper;
import com.spring.springboot.models.Notification;
import com.spring.springboot.services.interfaces.NotificationService;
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
@RequestMapping("/api/notifications")
public class NotificationController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final NotificationService notificationService;
    private final NotificationMapper notificationMapper;

    @Operation(
            summary = "Create a new notification",
            description = "Creates a new system-level notification record. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Notification successfully created.",
                    content = @Content(schema = @Schema(implementation = NotificationResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request body."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PostMapping(path = "/")
    public ResponseEntity<NotificationResponseDTO> create(@RequestBody NotificationRequestDTO requestDTO) {

        Notification notification = notificationMapper.toEntity(requestDTO);
        Notification savedNotification = notificationService.save(notification, requestDTO.getUserId());

        NotificationResponseDTO responseDTO = notificationMapper.toResponseDTO(savedNotification);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(
            summary = "List notifications (with filters)",
            description = "Retrieves a paginated list of notifications, filterable by status, user ID, and date range. The service layer should ensure non-admin users only see relevant notifications. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list.",
                    content = @Content(schema = @Schema(implementation = NotificationResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must be authenticated."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT','INTERPRETER','ADMINISTRATOR')")
    @GetMapping(path = "/")
    public ResponseEntity<Page<NotificationResponseDTO>> listAllNotifications(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDate,
            @RequestParam(required = false) Long userId,
            Pageable pageable) {

        NotificationFilterDTO filters = NotificationFilterDTO.builder()
                .fromDate(fromDate)
                .toDate(toDate)
                .userId(userId)
                .build();

        Page<NotificationResponseDTO> response = notificationService.findAll(filters, pageable);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(
            summary = "Get notification by ID",
            description = "Retrieves a specific notification record by its ID. (Service layer should enforce ownership). Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Notification successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = NotificationResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Notification not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User is not the recipient or an administrator."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT','INTERPRETER','ADMINISTRATOR')")
    @GetMapping(path = "/{id}")
    public ResponseEntity<NotificationResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Notification> foundNotification = notificationService.findOne(id);

        return foundNotification.map(notification -> {
            NotificationResponseDTO responseDTO = notificationMapper.toResponseDTO(notification);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(
            summary = "Update an existing notification record",
            description = "Updates the details of an existing notification (e.g., changing text or status). Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Notification successfully updated.",
                    content = @Content(schema = @Schema(implementation = NotificationResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Notification not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PutMapping(path = "/{id}")
    public ResponseEntity<NotificationResponseDTO> update(
            @PathVariable("id") Long id,
            @RequestBody NotificationRequestUpdateDTO notificationDTO) {

        if (!notificationService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        notificationDTO.setId(id);

        Notification incomingNotification = notificationMapper.toEntity(notificationDTO);
        Notification savedNotification = notificationService.save(incomingNotification);

        return new ResponseEntity<>(notificationMapper.toResponseDTO(savedNotification), HttpStatus.OK);
    }

    @Operation(
            summary = "Delete a notification record",
            description = "Permanently deletes a notification record by ID. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Notification successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Notification not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!notificationService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        notificationService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}