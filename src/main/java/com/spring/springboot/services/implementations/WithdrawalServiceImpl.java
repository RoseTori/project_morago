package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.filters.DepositFilterDTO;
import com.spring.springboot.dto.filters.WithdrawalFilterDTO;
import com.spring.springboot.dto.responses.DepositResponseDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.exceptions.InsufficientBalanceException;
import com.spring.springboot.mappers.WithdrawalMapper;
import com.spring.springboot.models.Deposit;
import com.spring.springboot.models.User;
import com.spring.springboot.models.Withdrawal;
import com.spring.springboot.repositories.Specifications.UserSpecification;
import com.spring.springboot.repositories.Specifications.WithdrawalSpecification;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.repositories.WithdrawalRepository;
import com.spring.springboot.services.interfaces.WithdrawalService;
import lombok.RequiredArgsConstructor;
import lombok.With;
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
public class WithdrawalServiceImpl implements WithdrawalService {
    private final WithdrawalRepository  withdrawalRepository;
    private final UserRepository userRepository;
    private final WithdrawalMapper  withdrawalMapper;

    @Override
    @Transactional
    public Withdrawal save(Withdrawal withdrawal, Long userId) {
        User user = userRepository.findByIdWithLock(userId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User not found with id: " + userId));

        BigDecimal withdrawalAmount = withdrawal.getSum();
        BigDecimal currentBalance = user.getBalance();

        if (currentBalance.compareTo(withdrawalAmount) < 0 ) {
            throw new InsufficientBalanceException(
                    "Insufficient balance. User ID: " + userId + ", Aviable Balance: " + currentBalance + ", Required: " + withdrawalAmount
            );
        }

        BigDecimal newBalance = currentBalance.subtract(withdrawalAmount);

        user.setBalance(newBalance);
        userRepository.save(user);

        withdrawal.setUser(user);
        if (withdrawal.getCreatedAt() == null) {
            withdrawal.setCreatedAt(LocalDateTime.now());
        }
        if (withdrawal.getStatus() == null || withdrawal.getStatus().isEmpty()) {
            withdrawal.setStatus("PENDING");
        }

        return withdrawalRepository.save(withdrawal);
    }

    @Override
    public Withdrawal save(Withdrawal withdrawal) {
        if (withdrawal.getCreatedAt() == null) {
            withdrawal.setCreatedAt(LocalDateTime.now());
        }

        return withdrawalRepository.save(withdrawal);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<WithdrawalResponseDTO> findAll(WithdrawalFilterDTO filters, Pageable pageable) {
        Specification<Withdrawal> withdrawalSpec = WithdrawalSpecification.build(filters);
        Page<Withdrawal> page = withdrawalRepository.findAll(withdrawalSpec, pageable);
        return page.map(withdrawalMapper::toResponseDTO);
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
