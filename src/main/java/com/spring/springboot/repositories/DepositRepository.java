package com.spring.springboot.repositories;

import com.spring.springboot.models.Deposit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDateTime;

public interface DepositRepository extends
        JpaRepository<Deposit, Long>,
        JpaSpecificationExecutor<Deposit> {

    Page<Deposit> findAllByUserId(Long userId, Pageable pageable);

}
