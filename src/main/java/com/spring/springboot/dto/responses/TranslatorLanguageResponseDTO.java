package com.spring.springboot.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TranslatorLanguageResponseDTO {
    private Long translatorId;
    private Long languageId;
}
