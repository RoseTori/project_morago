package com.spring.springboot.controllers;

import com.spring.springboot.dto.filters.DepositFilterDTO;
import com.spring.springboot.dto.requests.DepositRequestDTO;
import com.spring.springboot.dto.responses.DepositResponseDTO;
import com.spring.springboot.dto.updates.DepositRequestUpdateDTO;
import com.spring.springboot.mappers.DepositMapper;
import com.spring.springboot.models.Deposit;
import com.spring.springboot.services.interfaces.DepositService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/deposits")
@RequiredArgsConstructor
public class DepositController {
    private final DepositService depositService;
    private final DepositMapper depositMapper;

    @PostMapping(path = "/")
    public ResponseEntity<DepositResponseDTO> create(
             @RequestBody DepositRequestDTO requestDTO) {

        Deposit deposit =  depositMapper.toEntity(requestDTO);
        Deposit savedDeposit = depositService.save(deposit, requestDTO.getUserId());

        DepositResponseDTO responseDTO = depositMapper.toResponseDTO(savedDeposit);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping(path = "/")
    public ResponseEntity<Page<DepositResponseDTO>> listAllDeposits(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDate,
            @RequestParam(required = false) Long userId,
            Pageable pageable) {

        DepositFilterDTO filters = DepositFilterDTO.builder()
                .status(status)
                .fromDate(fromDate)
                .toDate(toDate)
                .userId(userId)
                .build();

        Page<DepositResponseDTO> response = depositService.findAll(filters, pageable);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<DepositResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Deposit> foundDeposit = depositService.findOne(id);

        return foundDeposit.map(deposit -> {
            DepositResponseDTO responseDTO = depositMapper.toResponseDTO(deposit);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<DepositResponseDTO> update(@PathVariable("id") Long id , @RequestBody DepositRequestUpdateDTO depositDTO) {
        if(!depositService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        depositDTO.setId(id);

        Deposit incomingDeposit = depositMapper.toEntity(depositDTO);
        Deposit savedDeposit = depositService.save(incomingDeposit);

        return new ResponseEntity<>(depositMapper.toResponseDTO(savedDeposit), HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if(!depositService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        depositService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
