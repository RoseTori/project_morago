package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.filters.DebtorFilterDTO;
import com.spring.springboot.dto.patches.DebtorRequestPatchDTO;
import com.spring.springboot.dto.responses.DebtorResponseDTO;
import com.spring.springboot.mappers.DebtorMapper;
import com.spring.springboot.models.Debtor;
import com.spring.springboot.models.User;
import com.spring.springboot.repositories.DebtorRepository;
import com.spring.springboot.repositories.Specifications.DebtorSpecification;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.services.interfaces.DebtorService;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DebtorServiceImpl implements DebtorService {

    private final UserRepository userRepository;
    private final DebtorRepository debtorRepository;
    private final DebtorMapper debtorMapper;

    @Override
    @Transactional
    public Debtor save(Debtor debtor, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User not found"));

        debtor.setUser(user);
        if(debtor.getCreatedAt() == null) {
            debtor.setCreatedAt(LocalDateTime.now());
        }

        return debtorRepository.save(debtor);
    }

    @Override
    public Debtor save(Debtor debtor) {
        if(debtor.getCreatedAt() == null) {
            debtor.setCreatedAt(LocalDateTime.now());
        }
        return debtorRepository.save(debtor);
    }

    @Override
    public Page<DebtorResponseDTO> findAll(Pageable pageable) {
        Page<Debtor> debtorPage = debtorRepository.findAll(pageable);
        return debtorPage.map(debtorMapper::toResponseDTO);
    }

    @Override
    public Page<DebtorResponseDTO> findAll(DebtorFilterDTO filters, Pageable pageable) {
        Specification<Debtor> spec = DebtorSpecification.build(filters);

        Page<Debtor> debtorPage = debtorRepository.findAll(spec, pageable);
        return debtorPage.map(debtorMapper::toResponseDTO);
    }

    @Override
    public Optional<Debtor> findOne(Long id) {
        return debtorRepository.findById(id);
    }

    @Override
    public Page<DebtorResponseDTO> findAllByUserId(Long userId, Pageable pageable) {
        Page<Debtor> debtorPage = debtorRepository.findAllByUserId(userId, pageable);
        return debtorPage.map(debtorMapper::toResponseDTO);
    }

    @Override
    public boolean isExists(Long id) {
        return debtorRepository.existsById(id);
    }

    @Override
    public void delete(Long id) {
        debtorRepository.deleteById(id);
    }

    @Transactional
    @Override
    public Debtor patchUpdateDebtor(Long id, DebtorRequestPatchDTO patchDTO) {
        Debtor existingDebtor = debtorRepository.findById(id)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Debtor record not found with ID: " + id));

        debtorMapper.updateDebtorFromPatchDTO(patchDTO, existingDebtor);
        existingDebtor.setUpdatedAt(LocalDateTime.now());

        return debtorRepository.save(existingDebtor);
    }
}
