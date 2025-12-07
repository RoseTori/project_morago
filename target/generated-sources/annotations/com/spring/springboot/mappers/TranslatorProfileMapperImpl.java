package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.TranslatorProfileRequestDTO;
import com.spring.springboot.dto.responses.TranslatorProfileResponseDTO;
import com.spring.springboot.dto.updates.TranslatorProfileRequestUpdateDTO;
import com.spring.springboot.models.TranslatorProfile;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-03T21:06:19+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class TranslatorProfileMapperImpl implements TranslatorProfileMapper {

    @Override
    public TranslatorProfile toEntity(TranslatorProfileRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TranslatorProfile.TranslatorProfileBuilder translatorProfile = TranslatorProfile.builder();

        translatorProfile.dateOfBirth( dto.getDateOfBirth() );
        translatorProfile.isAvailabel( dto.getIsAvailabel() );
        translatorProfile.isOnline( dto.getIsOnline() );
        translatorProfile.levelOfKorean( dto.getLevelOfKorean() );

        return translatorProfile.build();
    }

    @Override
    public TranslatorProfileResponseDTO toResponseDto(TranslatorProfile entity) {
        if ( entity == null ) {
            return null;
        }

        TranslatorProfileResponseDTO.TranslatorProfileResponseDTOBuilder translatorProfileResponseDTO = TranslatorProfileResponseDTO.builder();

        translatorProfileResponseDTO.id( entity.getId() );
        translatorProfileResponseDTO.dateOfBirth( entity.getDateOfBirth() );
        translatorProfileResponseDTO.isAvailabel( entity.getIsAvailabel() );
        translatorProfileResponseDTO.isOnline( entity.getIsOnline() );
        translatorProfileResponseDTO.levelOfKorean( entity.getLevelOfKorean() );

        return translatorProfileResponseDTO.build();
    }

    @Override
    public TranslatorProfile toEntity(TranslatorProfileRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TranslatorProfile.TranslatorProfileBuilder translatorProfile = TranslatorProfile.builder();

        translatorProfile.id( dto.getId() );
        translatorProfile.dateOfBirth( dto.getDateOfBirth() );
        translatorProfile.isAvailabel( dto.getIsAvailabel() );
        translatorProfile.isOnline( dto.getIsOnline() );
        translatorProfile.levelOfKorean( dto.getLevelOfKorean() );

        return translatorProfile.build();
    }
}
