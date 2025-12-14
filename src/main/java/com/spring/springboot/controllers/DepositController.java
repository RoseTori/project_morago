package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.DepositRequestDTO;
import com.spring.springboot.dto.responses.DepositResponseDTO;
import com.spring.springboot.mappers.DepositMapper;
import com.spring.springboot.models.Deposit;
import com.spring.springboot.services.interfaces.DepositService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/deposits")
@RequiredArgsConstructor
public class DepositController {

    private final DepositService depositService;
    private final DepositMapper depositMapper;

    @PostMapping("/")
    public ResponseEntity<DepositResponseDTO> create(
            @Valid @RequestBody DepositRequestDTO requestDTO
    ) {
        Deposit deposit = depositMapper.toEntity(requestDTO);
        Deposit saved = depositService.save(deposit, requestDTO.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(depositMapper.toResponseDTO(saved));
    }
}