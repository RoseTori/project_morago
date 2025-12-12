package com.spring.springboot.repositories.Specifications;

import com.spring.springboot.dto.filters.RatingFilterDTO;
import com.spring.springboot.models.Rating;
import org.springframework.data.jpa.domain.Specification;

public class RatingSpecification {
    public static Specification<Rating> build(RatingFilterDTO  filters) {
        Specification<Rating> spec = Specification.where(null);

        if (filters.getRatedId() != null) {
            spec = spec.and(((root, query, cb) -> cb.equal(root.get("rated").get("id"), filters.getRatedId())));
        }
        if (filters.getRaterId() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("rater").get("id"), filters.getRaterId()));
        }
        if (filters.getMinGrade()!= null) {
            spec = spec.and(((root, query, cb) -> cb.greaterThanOrEqualTo(root.get("grade"), filters.getMinGrade()) ));
        }
        if (filters.getMaxGrade()!= null) {
            spec = spec.and(((root, query, cb) -> cb.lessThanOrEqualTo(root.get("grade"), filters.getMaxGrade()) ));
        }
        if (filters.getFromDate() != null && filters.getToDate() != null) {
            spec = spec.and(((root, query, cb) ->
                    cb.between(root.get("createdAt"), filters.getFromDate(), filters.getToDate())));
        }
        return spec;
    }
}
