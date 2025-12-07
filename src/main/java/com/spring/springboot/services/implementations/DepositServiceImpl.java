package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.requests.DepositRequestDTO;
import com.spring.springboot.dto.responses.DepositResponseDTO;
import com.spring.springboot.mappers.DepositMapper;
import com.spring.springboot.models.Deposit;
import com.spring.springboot.models.User;
import com.spring.springboot.repositories.DepositRepository;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.services.interfaces.DepositService;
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
public class DepositServiceImpl implements DepositService {
    DepositMapper depositMapper;
    DepositRepository depositRepository;
    UserRepository userRepository;

    @Override
    @Transactional
    public Deposit save(Deposit deposit, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("User not found with id: " + userId));

        deposit.setUser(user);
        if (deposit.getCreatedAt() == null) {
            deposit.setCreatedAt(LocalDateTime.now());
        }
        if (deposit.getStatus() == null || deposit.getStatus().isEmpty()) {
            deposit.setStatus("PENDING");
        }

        return depositRepository.save(deposit);
    }

    @Override
    public Deposit save(Deposit deposit) {
        if (deposit.getCreatedAt() == null) {
            deposit.setCreatedAt(LocalDateTime.now());
        }
        deposit.setUpdatedAt(LocalDateTime.now());

        return depositRepository.save(deposit);
    }

    @Override
    public Page<DepositResponseDTO> findAll(Pageable pageable) {
        Page<Deposit> depositPage = depositRepository.findAll(pageable);
        return depositPage.map(depositMapper::toResponseDTO);
    }

    @Override
    public Optional<Deposit> findOne(Long id) {
        return depositRepository.findById(id);
    }

    @Override
    public Page<DepositResponseDTO> findAllByUserId(Long userId, Pageable pageable) {
        Page<Deposit> depositPage = depositRepository.findAllByUserId(userId, pageable);
        return depositPage.map(depositMapper::toResponseDTO);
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
