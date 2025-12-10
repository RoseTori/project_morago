package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.filters.RatingFilterDTO;
import com.spring.springboot.dto.responses.RatingResponseDTO;
import com.spring.springboot.models.Rating;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RatingService {
    Rating save(Rating rating, Long raterId, Long ratedId);

    Rating save(Rating rating);

    Optional<Rating> findOne(Long id);

    Page<RatingResponseDTO> findAll(RatingFilterDTO filter, Pageable pageable);

    boolean isExists(Long id);

    void delete(Long id);

    Page<RatingResponseDTO> findAllByRatedUserId(Long ratedId, Pageable pageable);
}
