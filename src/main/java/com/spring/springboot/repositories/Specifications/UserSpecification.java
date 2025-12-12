package com.spring.springboot.repositories.Specifications;

import com.spring.springboot.dto.filters.UserFilterDTO;
import com.spring.springboot.models.User;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {

    public static Specification<User> build(UserFilterDTO filters) {
        Specification<User> spec = Specification.where(null);

        if (filters.getId() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("id"), filters.getId()));
        }

        if (filters.getRole() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("role"), filters.getRole()));
        }

        if (filters.getIsActive() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("isActive"), filters.getIsActive()));
        }

        if (filters.getIsDebtor() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("isDebtor"), filters.getIsDebtor()));
        }

        if (filters.getFromDate() != null && filters.getToDate() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.between(root.get("createdAt"), filters.getFromDate(), filters.getToDate())
            );
        }
        return spec;
    }

}
