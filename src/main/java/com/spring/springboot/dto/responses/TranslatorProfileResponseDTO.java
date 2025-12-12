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
public class TranslatorProfileResponseDTO {

    private Long id;
    private String dateOfBirth;
    private String email;
    private Boolean isAvailabel;
    private Boolean isOnline;
    private String levelOfKorean;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
