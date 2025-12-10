package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.filters.WithdrawalFilterDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.models.Withdrawal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface WithdrawalService {

    Withdrawal save(Withdrawal withdrawal, Long userId);

    Withdrawal save(Withdrawal withdrawal);

    Page<WithdrawalResponseDTO> findAll(WithdrawalFilterDTO dto, Pageable pageable);

    Optional<Withdrawal> findOne(Long id);

    boolean isExists(Long id);

    void delete(Long id);

}
