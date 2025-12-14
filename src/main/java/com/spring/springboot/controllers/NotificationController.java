package com.spring.springboot.controllers;

import com.spring.springboot.dto.filters.NotificationFilterDTO;
import com.spring.springboot.dto.requests.NotificationRequestDTO;
import com.spring.springboot.dto.responses.NotificationResponseDTO;
import com.spring.springboot.dto.updates.NotificationRequestUpdateDTO;
import com.spring.springboot.mappers.NotificationMapper;
import com.spring.springboot.models.Notification;
import com.spring.springboot.services.interfaces.NotificationService;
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

    private final NotificationService notificationService;
    private final NotificationMapper notificationMapper;

    // Typically ADMIN/system creates notifications; keep admin-only unless you want users to self-create
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PostMapping(path = "/")
    public ResponseEntity<NotificationResponseDTO> create(@RequestBody NotificationRequestDTO requestDTO) {

        Notification notification = notificationMapper.toEntity(requestDTO);
        Notification savedNotification = notificationService.save(notification, requestDTO.getUserId());

        NotificationResponseDTO responseDTO = notificationMapper.toResponseDTO(savedNotification);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    // Users can list their own notifications (userId filter) + ADMIN sees all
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

    // User reads own notification + ADMIN reads any (ownership enforced in service if needed)
    @PreAuthorize("hasAnyRole('CLIENT','INTERPRETER','ADMINISTRATOR')")
    @GetMapping(path = "/{id}")
    public ResponseEntity<NotificationResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Notification> foundNotification = notificationService.findOne(id);

        return foundNotification.map(notification -> {
            NotificationResponseDTO responseDTO = notificationMapper.toResponseDTO(notification);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Update should be ADMIN-only unless you want users editing notifications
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