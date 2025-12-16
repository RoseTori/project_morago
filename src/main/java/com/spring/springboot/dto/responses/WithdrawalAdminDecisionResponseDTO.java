package com.spring.springboot.dto.responses;

import com.spring.springboot.models.WithdrawalStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class WithdrawalAdminDecisionResponseDTO {
    private Long withdrawalId;
    private Long userId;
    private BigDecimal amount;
    private WithdrawalStatus status;
    private String reviewNote;
    private LocalDateTime reviewedAt;
}