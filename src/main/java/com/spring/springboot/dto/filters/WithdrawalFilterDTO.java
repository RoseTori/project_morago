package com.spring.springboot.dto.filters;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WithdrawalFilterDTO {
    private String status;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private Long userId;
}
