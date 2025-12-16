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
public class DebtorFilterDTO {

    private Boolean isPaid;

    private Long userId;

    private LocalDateTime fromDate;
    private LocalDateTime toDate;

}
