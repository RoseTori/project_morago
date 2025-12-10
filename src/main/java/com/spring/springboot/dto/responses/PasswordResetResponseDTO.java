package com.spring.springboot.dto.responses;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PasswordResetResponseDTO {

    private Long id;
    private String phone;
    private String token;
    private Integer resetCode;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
