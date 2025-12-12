package com.spring.springboot.dto.filters;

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
public class RatingFilterDTO {
    private Long raterId;
    private Long ratedId;
    private BigDecimal minGrade;
    private BigDecimal maxGrade;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
}
