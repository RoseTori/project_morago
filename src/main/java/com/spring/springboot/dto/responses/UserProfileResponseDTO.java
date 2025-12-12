package com.spring.springboot.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserProfileResponseDTO {
    private Long id;
    private Boolean isFreeCallMade;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
