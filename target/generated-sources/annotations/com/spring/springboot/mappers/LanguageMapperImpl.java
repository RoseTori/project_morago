package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.LanguageRequestDTO;
import com.spring.springboot.dto.responses.LanguageResponseDTO;
import com.spring.springboot.dto.updates.LanguageRequestUpdateDTO;
import com.spring.springboot.models.Language;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-03T21:06:19+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class LanguageMapperImpl implements LanguageMapper {

    @Override
    public Language toEntity(LanguageRequestDTO languageRequestDTO) {
        if ( languageRequestDTO == null ) {
            return null;
        }

        Language.LanguageBuilder language = Language.builder();

        language.name( languageRequestDTO.getName() );

        return language.build();
    }

    @Override
    public Language toEntity(LanguageRequestUpdateDTO languageRequestUpdateDTO) {
        if ( languageRequestUpdateDTO == null ) {
            return null;
        }

        Language.LanguageBuilder language = Language.builder();

        language.id( languageRequestUpdateDTO.getId() );
        language.name( languageRequestUpdateDTO.getName() );

        return language.build();
    }

    @Override
    public LanguageResponseDTO toResponseDTO(Language language) {
        if ( language == null ) {
            return null;
        }

        LanguageResponseDTO.LanguageResponseDTOBuilder languageResponseDTO = LanguageResponseDTO.builder();

        languageResponseDTO.id( language.getId() );
        languageResponseDTO.name( language.getName() );

        return languageResponseDTO.build();
    }
}
