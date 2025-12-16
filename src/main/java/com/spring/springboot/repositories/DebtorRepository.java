package com.spring.springboot.repositories;

import com.spring.springboot.models.Debtor;
import com.spring.springboot.models.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DebtorRepository extends JpaRepository<Debtor, Long>,
        JpaSpecificationExecutor<Debtor> {
    Page<Debtor> findAllByUserId(Long userId, Pageable pageable);
}
