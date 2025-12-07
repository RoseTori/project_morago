package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.responses.NotificationResponseDTO;
import com.spring.springboot.models.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface NotificationService {
    Notification save(Notification notification, Long userId);

    Notification save(Notification notification);

    Page<NotificationResponseDTO> findAll(Pageable pageable);

    Optional<Notification> findOne(Long id);

    boolean isExists(Long id);

    void delete(Long id);

    Page<NotificationResponseDTO> findAllByUserId(Long userId, Pageable pageable);
}
