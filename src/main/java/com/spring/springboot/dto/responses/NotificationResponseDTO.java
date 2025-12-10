package com.spring.springboot.dto.responses;

import com.spring.springboot.models.User;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotificationResponseDTO {

    private Long id;
    private String title;
    private String text;
    private LocalDate date;
    private LocalTime time;
    private User user;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
