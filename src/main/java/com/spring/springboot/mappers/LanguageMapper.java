package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.LanguageRequestDTO;
import com.spring.springboot.dto.requests.LanguageRequestUpdateDTO;
import com.spring.springboot.dto.responses.LanguageResponseDTO;
import com.spring.springboot.models.Language;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LanguageMapper {

    Language toEntity(LanguageRequestDTO languageRequestDTO);

    Language toEntity(LanguageRequestUpdateDTO languageRequestUpdateDTO);

    LanguageResponseDTO toResponseDTO(Language language);
}
