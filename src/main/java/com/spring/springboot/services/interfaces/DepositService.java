package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.responses.DepositResponseDTO;
import com.spring.springboot.models.Deposit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DepositService {
    Deposit save(Deposit deposit, Long userId);

    Deposit save(Deposit deposit);

    Page<DepositResponseDTO> findAll(Pageable pageable);

    Optional<Deposit> findOne(Long id);

    boolean isExists(Long id);

    void delete(Long id);

    Page<DepositResponseDTO> findAllByUserId(Long userId, Pageable pageable);
}
