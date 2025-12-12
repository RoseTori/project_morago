package com.spring.springboot.repositories.Specifications;

import com.spring.springboot.dto.filters.NotificationFilterDTO;
import com.spring.springboot.models.Notification;
import org.springframework.data.jpa.domain.Specification;

import javax.management.NotificationFilter;

public class NotificationSpecification {

    public static Specification<Notification> build(NotificationFilterDTO filters) {
        Specification<Notification> spec = Specification.where(null);

        if (filters.getUserId() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("user").get("id"), filters.getUserId()));
        }
        if (filters.getFromDate() != null &&  filters.getToDate() != null) {
            spec = spec.and((root, query, cb)
                    -> cb.between(root.get("createdAt"), filters.getFromDate(), filters.getToDate())
            );
        }
        return spec;
    }
}
