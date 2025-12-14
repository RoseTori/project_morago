package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.filters.RatingFilterDTO;
import com.spring.springboot.dto.responses.RatingResponseDTO;
import com.spring.springboot.mappers.RatingMapper;
import com.spring.springboot.models.Rating;
import com.spring.springboot.models.User;
import com.spring.springboot.repositories.RatingRepository;
import com.spring.springboot.repositories.Specifications.RatingSpecification;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.services.interfaces.RatingService;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService {
    private final RatingMapper ratingMapper;
    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Rating save(Rating rating, Long raterId, Long ratedId) {
        User rater = userRepository.findById(raterId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Rater user not found with id: " + raterId));

        User rated = userRepository.findById(ratedId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User to be rated not found with id: " + ratedId));

        if (rater.getId().equals(rated.getId())) {
            throw new IllegalArgumentException("A user cannot rate themselves.");
        }

        rating.setRater(rater);
        rating.setRated(rated);

        if (rating.getCreatedAt() == null) {
            rating.setCreatedAt(LocalDateTime.now());
        }
        rating.setUpdatedAt(LocalDateTime.now());

        return ratingRepository.save(rating);
    }

    @Override
    public Rating save(Rating rating) {
        if (rating.getCreatedAt() == null) {
            rating.setCreatedAt(LocalDateTime.now());
        }
        rating.setUpdatedAt(LocalDateTime.now());
        return ratingRepository.save(rating);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RatingResponseDTO> findAll(RatingFilterDTO filters, Pageable pageable) {
        Specification<Rating> spec = RatingSpecification.build(filters);
        Page<Rating> ratings = ratingRepository.findAll(spec, pageable);
        return ratings.map(ratingMapper::toResponseDTO);
    }

    @Override
    public Optional<Rating> findOne(Long id) {
        return ratingRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RatingResponseDTO> findAllByRatedUserId(Long ratedId, Pageable pageable) {
        Page<Rating> ratingPage = ratingRepository.findAllByRated_Id(ratedId, pageable);
        return ratingPage.map(ratingMapper::toResponseDTO);
    }

    @Override
    public boolean isExists(Long id) {
        return ratingRepository.existsById(id);
    }

    @Override
    public void delete(Long id) {
        ratingRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isRater(Long ratingId, Long userId) {
        return ratingRepository.existsByIdAndRater_Id(ratingId, userId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isRated(Long ratingId, Long userId) {
        return ratingRepository.existsByIdAndRated_Id(ratingId, userId);
    }
}
