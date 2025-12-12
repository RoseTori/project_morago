package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.CategoryRequestDTO;
import com.spring.springboot.dto.responses.CategoryResponseDTO;
import com.spring.springboot.dto.updates.CategoryRequestUpdateDTO;
import com.spring.springboot.models.Category;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:02:00+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public Category toEntity(CategoryRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Category category = new Category();

        return category;
    }

    @Override
    public Category toEntity(CategoryRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Category category = new Category();

        return category;
    }

    @Override
    public CategoryResponseDTO toResponseDTO(Category category) {
        if ( category == null ) {
            return null;
        }

        CategoryResponseDTO categoryResponseDTO = new CategoryResponseDTO();

        return categoryResponseDTO;
    }
}
