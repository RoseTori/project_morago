package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.responses.NotificationResponseDTO;
import com.spring.springboot.mappers.NotificationMapper;
import com.spring.springboot.models.Notification;
import com.spring.springboot.models.User;
import com.spring.springboot.repositories.NotificationRepository;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.services.interfaces.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository  notificationRepository;
    private final UserRepository userRepository;
    private final NotificationMapper notificationMapper;

    @Override
    @Transactional
    public Notification save(Notification notification, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User not found with id: " + userId));

        notification.setUser(user);
        if (notification.getCreatedAt() == null) {
            notification.setCreatedAt(LocalDateTime.now());
        }
        return notificationRepository.save(notification);
    }

    @Override
    public Notification save(Notification notification) {
        if (notification.getCreatedAt() == null) {
            notification.setCreatedAt(LocalDateTime.now());
        }
        notification.setUpdatedAt(LocalDateTime.now());

        return notificationRepository.save(notification);
    }
    @Override
    public Page<NotificationResponseDTO> findAll(Pageable pageable) {
        Page<Notification> notificationPage = notificationRepository.findAll(pageable);
        return notificationPage.map(notificationMapper::toResponseDTO);
    }

    @Override
    public Optional<Notification> findOne(Long id) {
        return notificationRepository.findById(id);
    }

    @Override
    public Page<NotificationResponseDTO> findAllByUserId(Long userId, Pageable pageable) {
        Page<Notification> notificationPage = notificationRepository.findAllByUserId(userId, pageable);
        return notificationPage.map(notificationMapper::toResponseDTO);
    }

    @Override
    public boolean isExists(Long id) {
        return notificationRepository.existsById(id);
    }

    @Override
    public void delete(Long id) {
        notificationRepository.deleteById(id);
    }
}
