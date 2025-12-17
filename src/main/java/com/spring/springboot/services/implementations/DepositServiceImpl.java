package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.filters.DepositFilterDTO;
import com.spring.springboot.dto.responses.DepositResponseDTO;
import com.spring.springboot.mappers.DepositMapper;
import com.spring.springboot.models.Deposit;
import com.spring.springboot.models.User;
import com.spring.springboot.repositories.DepositRepository;
import com.spring.springboot.repositories.Specifications.DepositSpecification;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.services.interfaces.DepositService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepositServiceImpl implements DepositService {

    private static final Logger log = LoggerFactory.getLogger(DepositServiceImpl.class);

    private final DepositMapper depositMapper;
    private final DepositRepository depositRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Deposit save(Deposit deposit, Long userId) {

        User user = userRepository.findByIdWithLock(userId)
                .orElseThrow(() ->
                        new OpenApiResourceNotFoundException("User not found with id: " + userId));

        // Validate deposit amount
        BigDecimal depositAmount = deposit.getWon();
        if (depositAmount == null) {
            throw new IllegalArgumentException("Deposit amount (won) must not be null");
        }
        if (depositAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount (won) must be greater than 0");
        }

        // Null-safe balance
        BigDecimal currentBalance = user.getBalance();
        if (currentBalance == null) {
            currentBalance = BigDecimal.ZERO;
        }

        user.setBalance(currentBalance.add(depositAmount));
        userRepository.save(user); // persist balance update

        log.info(
                "DEPOSIT_ACCEPTED userId={} amount={} newBalance={}",
                user.getId(),
                depositAmount,
                user.getBalance()
        );

        deposit.setUser(user);

        if (deposit.getCreatedAt() == null) {
            deposit.setCreatedAt(LocalDateTime.now());
        }
        if (deposit.getStatus() == null || deposit.getStatus().isBlank()) {
            deposit.setStatus("PENDING");
        }

        return depositRepository.save(deposit);
    }

    @Override
    public Deposit save(Deposit deposit) {
        if (deposit.getUpdatedAt() == null) {
            deposit.setUpdatedAt(LocalDateTime.now());
        }
        return depositRepository.save(deposit);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DepositResponseDTO> findAll(DepositFilterDTO filters, Pageable pageable) {
        Specification<Deposit> spec = DepositSpecification.build(filters);
        return depositRepository
                .findAll(spec, pageable)
                .map(depositMapper::toResponseDTO);
    }

    @Override
    public Optional<Deposit> findOne(Long id) {
        return depositRepository.findById(id);
    }

    @Override
    public boolean isExists(Long id) {
        return depositRepository.existsById(id);
    }

    @Override
    public void delete(Long id) {
        depositRepository.deleteById(id);
    }
}