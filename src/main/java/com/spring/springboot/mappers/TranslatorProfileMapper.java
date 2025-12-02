package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.TranslatorProfileRequestDTO;
import com.spring.springboot.dto.requests.TranslatorProfileRequestUpdateDTO;
import com.spring.springboot.dto.responses.TranslatorProfileResponseDTO;
import com.spring.springboot.models.TranslatorProfile;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TranslatorProfileMapper {

    TranslatorProfile toEntity(TranslatorProfileRequestDTO dto);

    TranslatorProfileResponseDTO toResponseDto(TranslatorProfile entity);

    TranslatorProfile toEntity(TranslatorProfileRequestUpdateDTO dto);
}
