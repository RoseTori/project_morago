package com.spring.springboot.dto.updates;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DepositRequestUpdateDTO {
    private Long id;
    private String accountHodler;
    private String nameOfBank;
    private BigDecimal won;
    private String status;
    private Long userId;
}
