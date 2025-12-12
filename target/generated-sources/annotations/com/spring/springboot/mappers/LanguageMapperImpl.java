package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.LanguageRequestDTO;
import com.spring.springboot.dto.responses.LanguageResponseDTO;
import com.spring.springboot.dto.updates.LanguageRequestUpdateDTO;
import com.spring.springboot.models.Language;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:02:00+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class LanguageMapperImpl implements LanguageMapper {

    @Override
    public Language toEntity(LanguageRequestDTO languageRequestDTO) {
        if ( languageRequestDTO == null ) {
            return null;
        }

        Language language = new Language();

        return language;
    }

    @Override
    public Language toEntity(LanguageRequestUpdateDTO languageRequestUpdateDTO) {
        if ( languageRequestUpdateDTO == null ) {
            return null;
        }

        Language language = new Language();

        return language;
    }

    @Override
    public LanguageResponseDTO toResponseDTO(Language language) {
        if ( language == null ) {
            return null;
        }

        LanguageResponseDTO languageResponseDTO = new LanguageResponseDTO();

        return languageResponseDTO;
    }
}
