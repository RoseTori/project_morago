package com.spring.springboot.repositories;

import com.spring.springboot.models.Rating;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RatingRepository extends JpaRepository<Rating, Long>, JpaSpecificationExecutor<Rating> {

    Page<Rating> findAllByRated_Id(Long ratedId, Pageable pageable);

    boolean existsByIdAndRater_Id(Long id, Long raterId);

    boolean existsByIdAndRated_Id(Long id, Long ratedId);
}