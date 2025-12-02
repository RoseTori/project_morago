package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.TranslatorProfileRequestDTO;
import com.spring.springboot.dto.requests.TranslatorProfileRequestUpdateDTO;
import com.spring.springboot.dto.responses.TranslatorProfileResponseDTO;
import com.spring.springboot.models.TranslatorProfile;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-02T17:19:47+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class TranslatorProfileMapperImpl implements TranslatorProfileMapper {

    @Override
    public TranslatorProfile toEntity(TranslatorProfileRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TranslatorProfile translatorProfile = new TranslatorProfile();

        return translatorProfile;
    }

    @Override
    public TranslatorProfileResponseDTO toResponseDto(TranslatorProfile entity) {
        if ( entity == null ) {
            return null;
        }

        TranslatorProfileResponseDTO translatorProfileResponseDTO = new TranslatorProfileResponseDTO();

        return translatorProfileResponseDTO;
    }

    @Override
    public TranslatorProfile toEntity(TranslatorProfileRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TranslatorProfile translatorProfile = new TranslatorProfile();

        return translatorProfile;
    }
}
