package com.spring.springboot.mappers;

import com.spring.springboot.dto.patches.ThemeRequestPatchDTO;
import com.spring.springboot.dto.requests.ThemeRequestDTO;
import com.spring.springboot.dto.updates.ThemeRequestUpdateDTO;
import com.spring.springboot.dto.responses.ThemeResponseDTO;
import com.spring.springboot.models.Theme;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ThemeMapper {

    Theme toEntity(ThemeRequestDTO dto);

    Theme toEntity(ThemeRequestUpdateDTO dto);

    ThemeResponseDTO toResponseDTO(Theme entity);

    void updateThemeFromPatchDTO(ThemeRequestPatchDTO patchDTO, @MappingTarget Theme existingTheme);
}
