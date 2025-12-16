package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.filters.WithdrawalFilterDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.mappers.WithdrawalMapper;
import com.spring.springboot.models.User;
import com.spring.springboot.models.Withdrawal;
import com.spring.springboot.models.WithdrawalStatus;
import com.spring.springboot.repositories.Specifications.WithdrawalSpecification;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.repositories.WithdrawalRepository;
import com.spring.springboot.services.interfaces.WithdrawalService;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WithdrawalServiceImpl implements WithdrawalService {

    private final WithdrawalRepository withdrawalRepository;
    private final UserRepository userRepository;
    private final WithdrawalMapper withdrawalMapper;

    /**
     * INTERPRETER creates a withdrawal request.
     * IMPORTANT: No balance changes here.
     * Admin will approve/reject, and balance changes happen ONLY on approval.
     */
    @Override
    @Transactional
    public Withdrawal save(Withdrawal withdrawal, Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new OpenApiResourceNotFoundException("User not found with id: " + userId));

        withdrawal.setUser(user);

        // force workflow state
        withdrawal.setStatus(WithdrawalStatus.PENDING);
        withdrawal.setReviewNote(null);
        withdrawal.setReviewedAt(null);

        if (withdrawal.getCreatedAt() == null) {
            withdrawal.setCreatedAt(LocalDateTime.now());
        }

        withdrawal.setUpdatedAt(LocalDateTime.now());

        return withdrawalRepository.save(withdrawal);
    }

    /**
     * ADMIN update (if you keep it).
     * This should NOT be used to approve/reject; approval/rejection is done via AdminService.
     */
    @Override
    @Transactional
    public Withdrawal save(Withdrawal withdrawal) {
        withdrawal.setUpdatedAt(LocalDateTime.now());
        return withdrawalRepository.save(withdrawal);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<WithdrawalResponseDTO> findAll(WithdrawalFilterDTO filters, Pageable pageable) {
        Specification<Withdrawal> spec = WithdrawalSpecification.build(filters);
        return withdrawalRepository.findAll(spec, pageable)
                .map(withdrawalMapper::toResponseDTO);
    }

    @Override
    public Optional<Withdrawal> findOne(Long id) {
        return withdrawalRepository.findById(id);
    }

    @Override
    public boolean isExists(Long id) {
        return withdrawalRepository.existsById(id);
    }

    @Override
    public void delete(Long id) {
        withdrawalRepository.deleteById(id);
    }
}