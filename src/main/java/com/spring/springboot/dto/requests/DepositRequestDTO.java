package com.spring.springboot.dto.requests;

import com.spring.springboot.models.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DepositRequestDTO {
    private String accountHodler;
    private String nameOfBank;
    private BigDecimal won;
    private String status;
    private Long userId;
}
