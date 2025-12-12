package com.spring.springboot.mappers;

import com.spring.springboot.dto.patches.ThemeRequestPatchDTO;
import com.spring.springboot.dto.requests.ThemeRequestDTO;
import com.spring.springboot.dto.responses.ThemeResponseDTO;
import com.spring.springboot.dto.updates.ThemeRequestUpdateDTO;
import com.spring.springboot.models.Theme;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:02:00+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class ThemeMapperImpl implements ThemeMapper {

    @Override
    public Theme toEntity(ThemeRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Theme theme = new Theme();

        return theme;
    }

    @Override
    public Theme toEntity(ThemeRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Theme theme = new Theme();

        return theme;
    }

    @Override
    public ThemeResponseDTO toResponseDTO(Theme entity) {
        if ( entity == null ) {
            return null;
        }

        ThemeResponseDTO themeResponseDTO = new ThemeResponseDTO();

        return themeResponseDTO;
    }

    @Override
    public void updateThemeFromPatchDTO(ThemeRequestPatchDTO patchDTO, Theme existingTheme) {
        if ( patchDTO == null ) {
            return;
        }
    }
}
