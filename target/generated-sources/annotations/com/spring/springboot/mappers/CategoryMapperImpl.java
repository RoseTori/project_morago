package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.CategoryRequestDTO;
import com.spring.springboot.dto.responses.CategoryResponseDTO;
import com.spring.springboot.dto.updates.CategoryRequestUpdateDTO;
import com.spring.springboot.models.Category;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-03T21:06:19+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public Category toEntity(CategoryRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Category.CategoryBuilder category = Category.builder();

        category.name( dto.getName() );
        category.isActive( dto.getIsActive() );

        return category.build();
    }

    @Override
    public Category toEntity(CategoryRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Category.CategoryBuilder category = Category.builder();

        category.id( dto.getId() );
        category.name( dto.getName() );
        category.isActive( dto.getIsActive() );

        return category.build();
    }

    @Override
    public CategoryResponseDTO toResponseDTO(Category category) {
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
