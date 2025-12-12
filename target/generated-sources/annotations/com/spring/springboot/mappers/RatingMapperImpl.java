package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.RatingRequestDTO;
import com.spring.springboot.dto.responses.RatingResponseDTO;
import com.spring.springboot.dto.updates.RatingRequestUpdateDTO;
import com.spring.springboot.models.Rating;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:02:00+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class RatingMapperImpl implements RatingMapper {

    @Override
    public Rating toEntity(RatingRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Rating rating = new Rating();

        return rating;
    }

    @Override
    public RatingResponseDTO toResponseDTO(Rating entity) {
        if ( entity == null ) {
            return null;
        }

        RatingResponseDTO ratingResponseDTO = new RatingResponseDTO();

        return ratingResponseDTO;
    }

    @Override
    public Rating toEntity(RatingRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Rating rating = new Rating();

        return rating;
    }
}
