package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.RatingRequestDTO;
import com.spring.springboot.dto.responses.RatingResponseDTO;
import com.spring.springboot.dto.updates.RatingRequestUpdateDTO;
import com.spring.springboot.models.Rating;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RatingMapper {

    Rating toEntity(RatingRequestUpdateDTO dto);

    RatingResponseDTO toResponseDTO(Rating entity);

    Rating toEntity(RatingRequestDTO dto);
}
