package com.spring.springboot.controllers;

import com.spring.springboot.dto.patches.PasswordResetValidationDTO;
import com.spring.springboot.dto.requests.PasswordResetRequestDTO;
import com.spring.springboot.dto.responses.PasswordResetResponseDTO;
import com.spring.springboot.mappers.PasswordResetMapper;
import com.spring.springboot.models.PasswordReset;
import com.spring.springboot.services.interfaces.PasswordResetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/password-resets")
public class PasswordResetController {

    private final PasswordResetService passwordResetService;
    private final PasswordResetMapper passwordResetMapper;

    @PostMapping(path = "/")
    public ResponseEntity<PasswordResetResponseDTO> initiateReset(
            @RequestBody PasswordResetRequestDTO requestDTO) {

        PasswordReset savedRequest = passwordResetService.initiateReset(requestDTO.getPhone());

        PasswordResetResponseDTO responseDTO = passwordResetMapper.toResponseDTO(savedRequest);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping(path = "/validate")
    public ResponseEntity<PasswordResetResponseDTO> validateCode(
            @RequestBody PasswordResetValidationDTO validationDTO) {

        Optional<PasswordReset> foundRequest = passwordResetService.findByPhoneAndResetCode(
                validationDTO.getPhone(),
                validationDTO.getResetCode()
        );

        return foundRequest.map(request -> {
            PasswordResetResponseDTO responseDTO = passwordResetMapper.toResponseDTO(request);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if(!passwordResetService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        passwordResetService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
