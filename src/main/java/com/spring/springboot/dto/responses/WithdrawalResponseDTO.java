package com.spring.springboot.dto.responses;

import com.spring.springboot.models.WithdrawalStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WithdrawalResponseDTO {
    private Long id;
    private Long userId;
    private BigDecimal amount;
    private WithdrawalStatus status;
    private LocalDateTime createdAt;
}