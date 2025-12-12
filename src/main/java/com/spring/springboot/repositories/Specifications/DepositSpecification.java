package com.spring.springboot.repositories.Specifications;

import com.spring.springboot.dto.filters.DepositFilterDTO;
import com.spring.springboot.models.Deposit;
import org.springframework.data.jpa.domain.Specification;

public class DepositSpecification {

    public static Specification<Deposit> build(DepositFilterDTO filters) {
        Specification<Deposit> spec = Specification.where(null);

        if (filters.getStatus() != null && !filters.getStatus().isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("status"), filters.getStatus()));
        }

        if (filters.getUserId() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("user").get("id"), filters.getUserId()));
        }

        if (filters.getFromDate() != null && filters.getToDate() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.between(root.get("createdAt"), filters.getFromDate(), filters.getToDate())
            );
        }
        return spec;
    }
}
