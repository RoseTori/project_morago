package com.spring.springboot.dto.responses;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserStatusResponseDTO {
    private Long id;
    private Boolean isActive;
}