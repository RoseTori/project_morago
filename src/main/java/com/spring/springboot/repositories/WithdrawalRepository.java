package com.spring.springboot.repositories;

import com.spring.springboot.models.Withdrawal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDateTime;

public interface WithdrawalRepository extends
        JpaRepository<Withdrawal,Long>,
        JpaSpecificationExecutor<Withdrawal> {

    Page<Withdrawal> findAllByUserId(Long userId, Pageable pageable);
}
