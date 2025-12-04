package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.mappers.WithdrawalMapper;
import com.spring.springboot.models.User;
import com.spring.springboot.models.Withdrawal;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.repositories.WithdrawalRepository;
import com.spring.springboot.services.interfaces.WithdrawalService;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WithdrawalServiceImpl implements WithdrawalService {
    private WithdrawalRepository  withdrawalRepository;
    private UserRepository userRepository;
    private WithdrawalMapper  withdrawalMapper;

    @Override
    @Transactional
    public Withdrawal save(Withdrawal withdrawal, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User not found with id: " + userId));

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
        withdrawal.setUpdatedAt(LocalDateTime.now());

        return withdrawalRepository.save(withdrawal);
    }

    @Override
    public Page<WithdrawalResponseDTO> findAll(Pageable pageable) {
        Page<Withdrawal> withdrawalPage = withdrawalRepository.findAll(pageable);
        return withdrawalPage.map(withdrawalMapper::toResponseDTO);
    }

    @Override
    public Optional<Withdrawal> findOne(Long id) {
        return withdrawalRepository.findById(id);
    }

    @Override
    public Page<WithdrawalResponseDTO> findAllByUserId(Long userId, Pageable pageable) {
        Page<Withdrawal> withdrawalPage = withdrawalRepository.findAllByUserId(userId, pageable);
        return withdrawalPage.map(withdrawalMapper::toResponseDTO);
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
