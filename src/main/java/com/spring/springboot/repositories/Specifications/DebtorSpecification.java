package com.spring.springboot.repositories.Specifications;

import com.spring.springboot.dto.filters.DebtorFilterDTO;
import com.spring.springboot.models.Debtor;
import org.springframework.data.jpa.domain.Specification;

public class DebtorSpecification {

    public static Specification<Debtor> build(DebtorFilterDTO filters) {
        Specification<Debtor> spec = Specification.where(null);

        if (filters.getIsPaid() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("isPaid"), filters.getIsPaid()));
        }

        if(filters.getUserId() != null){
            spec = spec.and((root, query, cb) -> cb.equal(root.get("user").get("id"), filters.getUserId()));
        }

        if(filters.getFromDate() != null && filters.getToDate() != null){
            spec = spec.and((root, query, cb) ->
                    cb.between(root.get("createdAt"), filters.getFromDate(), filters.getToDate())
            );
        } else if (filters.getFromDate() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("createdAt"), filters.getFromDate())
            );
        } else if (filters.getToDate() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("createdAt"), filters.getToDate())
            );
        }

        return spec;
    }

}
