package com.spring.springboot.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RatingResponseDTO {
    private Long id;
    private BigDecimal grade;
    private UserResponeDTO rater;
    private UserResponeDTO rated;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
