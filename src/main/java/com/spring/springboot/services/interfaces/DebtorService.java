package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.filters.DebtorFilterDTO;
import com.spring.springboot.dto.patches.DebtorRequestPatchDTO;
import com.spring.springboot.dto.responses.DebtorResponseDTO;
import com.spring.springboot.dto.responses.NotificationResponseDTO;
import com.spring.springboot.models.Debtor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DebtorService {
    Debtor save(Debtor debtor);

    Debtor save(Debtor debtor, Long userId);

    Page<DebtorResponseDTO> findAll(Pageable pageable);

    Page<DebtorResponseDTO> findAll(DebtorFilterDTO filters, Pageable pageable);

    Optional<Debtor> findOne(Long id);

    boolean isExists(Long id);

    void delete(Long id);

    Page<DebtorResponseDTO> findAllByUserId(Long userId, Pageable pageable);

    Debtor patchUpdateDebtor(Long id, DebtorRequestPatchDTO patchDTO);
}
