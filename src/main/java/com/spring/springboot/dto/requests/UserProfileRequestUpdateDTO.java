package com.spring.springboot.dto.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserProfileRequestUpdateDTO {
    private Long id;
    private Boolean isFreeCallMade;
}
