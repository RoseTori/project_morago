package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.CallRequestDTO;
import com.spring.springboot.dto.responses.CallResponseDTO;
import com.spring.springboot.dto.updates.CallStatusUpdateDTO;
import com.spring.springboot.mappers.CallMapper;
import com.spring.springboot.models.Call;
import com.spring.springboot.repositories.CallRepository;
import com.spring.springboot.services.interfaces.CallService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calls")
@RequiredArgsConstructor
public class CallController {
    private final CallService callService;
    private final CallMapper callMapper;

    @PostMapping
    public ResponseEntity<CallResponseDTO> createCall(@RequestBody CallRequestDTO request) {
        Call call = callService.createCall(request);
        CallResponseDTO callResponse = callMapper.toResponseDTO(call);
        return new ResponseEntity<>(callResponse, HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CallResponseDTO> updateStatus(
            @PathVariable Long id,
            @RequestBody CallStatusUpdateDTO updateDTO) {

        Call call = callService.updateCallStatus(id, updateDTO);
        CallResponseDTO callResponse = callMapper.toResponseDTO(call);
        return new ResponseEntity<>(callResponse, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CallResponseDTO> getCall(@PathVariable Long id) {
        Call call = callService.findOne(id);
        CallResponseDTO callResponse = callMapper.toResponseDTO(call);
        return new ResponseEntity<>(callResponse, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCall(@PathVariable Long id) {
        callService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
