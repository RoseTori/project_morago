package com.spring.springboot.repositories;

import com.spring.springboot.models.Withdrawal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WithdrawalRepository extends JpaRepository<Withdrawal,Long> {
    Page<Withdrawal> findAllByUserId(Long userId, Pageable pageable);
}
