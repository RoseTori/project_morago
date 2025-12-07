package com.spring.springboot.controllers;

import com.spring.springboot.dto.patches.DebtorRequestPatchDTO;
import com.spring.springboot.dto.requests.DebtorRequestDTO;
import com.spring.springboot.dto.responses.DebtorResponseDTO;
import com.spring.springboot.dto.updates.DebtorRequestUpdateDTO;
import com.spring.springboot.mappers.DebtorMapper;
import com.spring.springboot.models.Debtor;
import com.spring.springboot.services.interfaces.DebtorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/debtors")
public class DebtorController {

    private final DebtorService debtorService;
    private final DebtorMapper debtorMapper;

    @PostMapping(path = "/")
    public ResponseEntity<DebtorResponseDTO> create(
            @RequestBody DebtorRequestDTO requestDTO) {

        Debtor debtor =  debtorMapper.toEntity(requestDTO);
        Debtor savedDebtor = debtorService.save(debtor, requestDTO.getUserId());

        DebtorResponseDTO responseDTO = debtorMapper.toResponseDTO(savedDebtor);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping(path = "/")
    public ResponseEntity<Page<DebtorResponseDTO>> listAllDebtors(Pageable pageable) {
        Page<DebtorResponseDTO> debtorDTO = debtorService.findAll(pageable);
        return new ResponseEntity<>(debtorDTO, HttpStatus.OK);
    }

    @GetMapping(path = "/user/{userId}")
    public ResponseEntity<Page<DebtorResponseDTO>> listDebtorsForUser(@PathVariable("userId") Long userId, Pageable pageable) {
        Page<DebtorResponseDTO> debtorDTO = debtorService.findAllByUserId(userId, pageable);
        return new ResponseEntity<>(debtorDTO, HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<DebtorResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Debtor> foundDebtor = debtorService.findOne(id);

        return foundDebtor.map(debtor -> {
            DebtorResponseDTO responseDTO = debtorMapper.toResponseDTO(debtor);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<DebtorResponseDTO> update(@PathVariable("id") Long id ,@RequestBody DebtorRequestUpdateDTO debtorDTO) {
        if(!debtorService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        debtorDTO.setId(id);

        Debtor incomingDebtor = debtorMapper.toEntity(debtorDTO);
        Debtor savedDebtor = debtorService.save(incomingDebtor);

        return new ResponseEntity<>(debtorMapper.toResponseDTO(savedDebtor), HttpStatus.OK);
    }

    @PatchMapping(path = "/{id}")
    public ResponseEntity<DebtorResponseDTO> patchUpdate(@PathVariable("id") Long id, @RequestBody DebtorRequestPatchDTO patchDTO) {
        if (!debtorService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Debtor updatedDebtor = debtorService.patchUpdateDebtor(id, patchDTO);

        return new ResponseEntity<>(debtorMapper.toResponseDTO(updatedDebtor), HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if(!debtorService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        debtorService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
