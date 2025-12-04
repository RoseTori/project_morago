package com.spring.springboot.repositories;

import com.spring.springboot.models.Deposit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepositRepository extends JpaRepository<Deposit, Long> {
    Page<Deposit> findAllByUserId(Long userId, Pageable pageable);

}
