package com.spring.springboot.repositories;

import com.spring.springboot.models.Withdrawal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface WithdrawalRepository extends
        JpaRepository<Withdrawal,Long>,
        JpaSpecificationExecutor<Withdrawal> {

    Optional<Withdrawal> findByIdAndUserId(Long id, Long userId);

    boolean existsByIdAndUserId(Long id, Long userId);
}