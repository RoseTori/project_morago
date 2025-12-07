package com.spring.springboot.dto.updates;

import com.spring.springboot.dto.responses.UserResponeDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RatingRequestUpdateDTO {
    private Long id;
    private BigDecimal grade;
    private Long raterId;
    private Long ratedId;
}
