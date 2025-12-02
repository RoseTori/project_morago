package com.spring.springboot.dto.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TranslatorProfileRequestDTO {

    @NotBlank(message = "Date of birth is required")
    private String dateOfBirth;
    private Boolean isAvailabel;
    private Boolean isOnline;
    @NotBlank(message = "Level of korean is required")
    private String levelOfKorean;
}
