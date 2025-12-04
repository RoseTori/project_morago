package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.TranslatorLanguageRequestDTO;
import com.spring.springboot.dto.responses.TranslatorLanguageResponseDTO;
import com.spring.springboot.models.TranslatorLanguage;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TranslatorLanguageMapper {

    TranslatorLanguage toEntity (TranslatorLanguageRequestDTO dto);

    TranslatorLanguageResponseDTO toResponseDTO (TranslatorLanguage entity);
}
