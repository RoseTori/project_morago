package com.spring.springboot.repositories;

import com.spring.springboot.models.Debtor;
import com.spring.springboot.models.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DebtorRepository extends JpaRepository<Debtor, Long> {
    Page<Debtor> findAllByUserId(Long userId, Pageable pageable);
}
