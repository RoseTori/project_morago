package com.spring.springboot.repositories;

import com.spring.springboot.models.Deposit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface DepositRepository extends
        JpaRepository<Deposit, Long>,
        JpaSpecificationExecutor<Deposit> {

    Optional<Deposit> findByIdAndUserId(Long id, Long userId);

    boolean existsByIdAndUserId(Long id, Long userId);
}