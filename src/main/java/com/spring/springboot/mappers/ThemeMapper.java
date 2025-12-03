package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.ThemeRequestDTO;
import com.spring.springboot.dto.requests.ThemeRequestUpdateDTO;
import com.spring.springboot.dto.responses.ThemeResponseDTO;
import com.spring.springboot.models.Theme;
import org.mapstruct.Mapper;
import org.springframework.context.annotation.ScopeMetadata;

@Mapper(componentModel = "spring")
public interface ThemeMapper {

    Theme toEntity(ThemeRequestDTO dto);

    Theme toEntity(ThemeRequestUpdateDTO dto);

    ThemeResponseDTO toResponseDTO(Theme entity);
}
