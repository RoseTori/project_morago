package com.spring.springboot.dto.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ThemeRequestUpdateDTO {
    private Long  id;
    private String name;
    private String koreanTitle;
    private BigDecimal price;
    private BigDecimal nightPrice;
    private String description;
    private Boolean isPopular;
    private Long iconId;
    private Long categoryId;
}
