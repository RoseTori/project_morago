package com.spring.springboot.dto.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TranslatorProfileRequestUpdateDTO {
    private Long id;
    private String dateOfBirth;
    private String email;
    private Boolean isAvailabel;
    private Boolean isOnline;
    private String levelOfKorean;
}
