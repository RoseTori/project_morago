package com.spring.springboot.repositories;

import com.spring.springboot.models.Rating;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatingRepository extends JpaRepository<Rating,Long> {
    Page<Rating> findAllByRatedId(Long ratedId, Pageable pageable);
}
