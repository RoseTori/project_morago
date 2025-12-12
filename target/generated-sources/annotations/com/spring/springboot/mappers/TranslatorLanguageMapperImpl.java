package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.TranslatorLanguageRequestDTO;
import com.spring.springboot.dto.responses.TranslatorLanguageResponseDTO;
import com.spring.springboot.models.TranslatorLanguage;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:02:00+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class TranslatorLanguageMapperImpl implements TranslatorLanguageMapper {

    @Override
    public TranslatorLanguage toEntity(TranslatorLanguageRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TranslatorLanguage translatorLanguage = new TranslatorLanguage();

        return translatorLanguage;
    }

    @Override
    public TranslatorLanguageResponseDTO toResponseDTO(TranslatorLanguage entity) {
        if ( entity == null ) {
            return null;
        }

        TranslatorLanguageResponseDTO translatorLanguageResponseDTO = new TranslatorLanguageResponseDTO();

        return translatorLanguageResponseDTO;
    }
}
