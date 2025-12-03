package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.CategoryRequestDTO;
import com.spring.springboot.dto.requests.CategoryRequestUpdateDTO;
import com.spring.springboot.dto.responses.CategoryResponseDTO;
import com.spring.springboot.models.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category toEntity(CategoryRequestDTO dto);

    Category toEntity(CategoryRequestUpdateDTO dto);

    CategoryResponseDTO toResponseDTO(Category category);
}
