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
public class FileResponseDTO {
    private Long id;
    private String originalTitle;
    private String path;
    private String type;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
