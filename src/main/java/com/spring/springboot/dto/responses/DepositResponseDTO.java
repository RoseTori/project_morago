package com.spring.springboot.dto.responses;

import com.spring.springboot.models.User;
import jakarta.persistence.*;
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
public class DepositResponseDTO {
    private String accountHodler;
    private String nameOfBank;
    private BigDecimal won;
    private String status;
    private UserResponeDTO user;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
