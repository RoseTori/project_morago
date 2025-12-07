package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.TranslatorLanguageRequestDTO;
import com.spring.springboot.dto.responses.TranslatorLanguageResponseDTO;
import com.spring.springboot.models.TranslatorLanguage;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-07T21:01:56+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class TranslatorLanguageMapperImpl implements TranslatorLanguageMapper {

    @Override
    public TranslatorLanguage toEntity(TranslatorLanguageRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TranslatorLanguage.TranslatorLanguageBuilder translatorLanguage = TranslatorLanguage.builder();

        return translatorLanguage.build();
    }

    @Override
    public TranslatorLanguageResponseDTO toResponseDTO(TranslatorLanguage entity) {
        if ( entity == null ) {
            return null;
        }

        TranslatorLanguageResponseDTO.TranslatorLanguageResponseDTOBuilder translatorLanguageResponseDTO = TranslatorLanguageResponseDTO.builder();

        return translatorLanguageResponseDTO.build();
    }
}
