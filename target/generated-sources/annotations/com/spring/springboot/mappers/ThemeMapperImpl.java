package com.spring.springboot.mappers;

import com.spring.springboot.dto.patches.ThemeRequestPatchDTO;
import com.spring.springboot.dto.requests.ThemeRequestDTO;
import com.spring.springboot.dto.responses.CategoryResponseDTO;
import com.spring.springboot.dto.responses.ThemeResponseDTO;
import com.spring.springboot.dto.updates.ThemeRequestUpdateDTO;
import com.spring.springboot.models.Category;
import com.spring.springboot.models.Theme;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-07T21:01:56+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class ThemeMapperImpl implements ThemeMapper {

    @Override
    public Theme toEntity(ThemeRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Theme.ThemeBuilder theme = Theme.builder();

        theme.name( dto.getName() );
        theme.koreanTitle( dto.getKoreanTitle() );
        theme.price( dto.getPrice() );
        theme.nightPrice( dto.getNightPrice() );
        theme.description( dto.getDescription() );
        theme.isPopular( dto.getIsPopular() );

        return theme.build();
    }

    @Override
    public Theme toEntity(ThemeRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Theme.ThemeBuilder theme = Theme.builder();

        theme.id( dto.getId() );
        theme.name( dto.getName() );
        theme.koreanTitle( dto.getKoreanTitle() );
        theme.price( dto.getPrice() );
        theme.nightPrice( dto.getNightPrice() );
        theme.description( dto.getDescription() );
        theme.isPopular( dto.getIsPopular() );

        return theme.build();
    }

    @Override
    public ThemeResponseDTO toResponseDTO(Theme entity) {
        if ( entity == null ) {
            return null;
        }

        ThemeResponseDTO.ThemeResponseDTOBuilder themeResponseDTO = ThemeResponseDTO.builder();

        themeResponseDTO.id( entity.getId() );
        themeResponseDTO.name( entity.getName() );
        themeResponseDTO.koreanTitle( entity.getKoreanTitle() );
        themeResponseDTO.price( entity.getPrice() );
        themeResponseDTO.nightPrice( entity.getNightPrice() );
        themeResponseDTO.description( entity.getDescription() );
        themeResponseDTO.isPopular( entity.getIsPopular() );
        themeResponseDTO.category( categoryToCategoryResponseDTO( entity.getCategory() ) );

        return themeResponseDTO.build();
    }

    @Override
    public void updateThemeFromPatchDTO(ThemeRequestPatchDTO patchDTO, Theme existingTheme) {
        if ( patchDTO == null ) {
            return;
        }

        existingTheme.setName( patchDTO.getName() );
    }

    protected CategoryResponseDTO categoryToCategoryResponseDTO(Category category) {
        if ( category == null ) {
            return null;
        }

        CategoryResponseDTO.CategoryResponseDTOBuilder categoryResponseDTO = CategoryResponseDTO.builder();

        categoryResponseDTO.id( category.getId() );
        categoryResponseDTO.name( category.getName() );
        categoryResponseDTO.isActive( category.getIsActive() );

        return categoryResponseDTO.build();
    }
}
