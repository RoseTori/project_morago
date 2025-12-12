package com.spring.springboot.repositories.Specifications;

import com.spring.springboot.dto.filters.WithdrawalFilterDTO;
import com.spring.springboot.models.Withdrawal;
import org.springframework.data.jpa.domain.Specification;

public class WithdrawalSpecification {

    public static Specification<Withdrawal> build(WithdrawalFilterDTO filters) {
        Specification<Withdrawal> spec = Specification.where(null);

        if (filters.getStatus() != null && !filters.getStatus().isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("status"), filters.getStatus()));
        }

        if(filters.getUserId() != null){
            spec = spec.and((root, query, cb) -> cb.equal(root.get("user").get("id"), filters.getUserId()));
        }

        if(filters.getFromDate() != null && filters.getToDate() != null){
            spec = spec.and((root, query, cb) ->
                    cb.between(root.get("createdAt"), filters.getFromDate(), filters.getToDate())
            );
        }
        return spec;
    }
}
