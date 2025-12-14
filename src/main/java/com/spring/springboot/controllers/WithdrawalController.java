package com.spring.springboot.controllers;

import com.spring.springboot.dto.filters.WithdrawalFilterDTO;
import com.spring.springboot.dto.requests.WithdrawalRequestDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.dto.updates.WithdrawalRequestUpdateDTO;
import com.spring.springboot.mappers.WithdrawalMapper;
import com.spring.springboot.models.Withdrawal;
import com.spring.springboot.services.interfaces.WithdrawalService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/withdrawals")
@RequiredArgsConstructor
public class WithdrawalController {

    private final WithdrawalService withdrawalService;
    private final WithdrawalMapper withdrawalMapper;

    // INTERPRETER creates withdrawals (or ADMIN)
    @PreAuthorize("hasRole('INTERPRETER') or hasRole('ADMINISTRATOR')")
    @PostMapping(path = "/")
    public ResponseEntity<WithdrawalResponseDTO> create(@RequestBody WithdrawalRequestDTO requestDTO) {

        Withdrawal withdrawal = withdrawalMapper.toEntity(requestDTO);
        Withdrawal savedWithdrawal = withdrawalService.save(withdrawal, requestDTO.getUserId());

        WithdrawalResponseDTO responseDTO = withdrawalMapper.toResponseDTO(savedWithdrawal);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    // INTERPRETER sees own withdrawals (userId filter) + ADMIN sees all
    @PreAuthorize("hasRole('INTERPRETER') or hasRole('ADMINISTRATOR')")
    @GetMapping(path = "/")
    public ResponseEntity<Page<WithdrawalResponseDTO>> listAllDeposits(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDate,
            @RequestParam(required = false) Long userId,
            Pageable pageable) {

        WithdrawalFilterDTO filters = WithdrawalFilterDTO.builder()
                .status(status)
                .fromDate(fromDate)
                .toDate(toDate)
                .userId(userId)
                .build();

        Page<WithdrawalResponseDTO> response = withdrawalService.findAll(filters, pageable);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // INTERPRETER reads own withdrawal + ADMIN reads any (ownership enforced in service if needed)
    @PreAuthorize("hasRole('INTERPRETER') or hasRole('ADMINISTRATOR')")
    @GetMapping(path = "/{id}")
    public ResponseEntity<WithdrawalResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Withdrawal> foundWithdrawal = withdrawalService.findOne(id);

        return foundWithdrawal.map(withdrawal -> {
            WithdrawalResponseDTO responseDTO = withdrawalMapper.toResponseDTO(withdrawal);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Update should be ADMIN-only
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PutMapping(path = "/{id}")
    public ResponseEntity<WithdrawalResponseDTO> update(
            @PathVariable("id") Long id,
            @RequestBody WithdrawalRequestUpdateDTO withdrawalDTO) {

        if (!withdrawalService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        withdrawalDTO.setId(id);

        Withdrawal incomingWithdrawal = withdrawalMapper.toEntity(withdrawalDTO);
        Withdrawal savedWithdrawal = withdrawalService.save(incomingWithdrawal);

        return new ResponseEntity<>(withdrawalMapper.toResponseDTO(savedWithdrawal), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!withdrawalService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        withdrawalService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}