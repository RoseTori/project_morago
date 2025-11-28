package com.spring.springboot.controllers;

import com.spring.springboot.dto.TranslatorProfileRequestDTO;
import com.spring.springboot.dto.TranslatorProfileRequestUpdateDTO;
import com.spring.springboot.dto.TranslatorProfileResponseDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.services.TranslatorProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/profiles/translator")
public class TranslatorProfileController {

    private TranslatorProfileService translatorProfileService;
    private Mapper<TranslatorProfile, TranslatorProfileResponseDTO> mapperResponse;
    private Mapper<TranslatorProfile, TranslatorProfileRequestDTO> mapperRequest;
    private Mapper<TranslatorProfile, TranslatorProfileRequestUpdateDTO> mapperUpdate;

    public TranslatorProfileController(Mapper<TranslatorProfile, TranslatorProfileRequestUpdateDTO> mapperUpdate,
                                       Mapper<TranslatorProfile, TranslatorProfileRequestDTO> mapperRequest,
                                       Mapper<TranslatorProfile, TranslatorProfileResponseDTO> mapperResponse,
                                       TranslatorProfileService translatorProfileService) {
        this.mapperUpdate = mapperUpdate;
        this.mapperRequest = mapperRequest;
        this.mapperResponse = mapperResponse;
        this.translatorProfileService = translatorProfileService;
    }

    @PostMapping(path = "/create")
    public TranslatorProfileRequestDTO create(@RequestBody TranslatorProfileRequestDTO translatorProfile) {
        TranslatorProfile profile = mapperRequest.mapToEntity(translatorProfile);

        if(profile.getCreatedAt() == null) {
            profile.setCreatedAt(LocalDateTime.now());
        }

        TranslatorProfile savedProfile = translatorProfileService.save(profile);

        return mapperRequest.mapToDTO(savedProfile);
    }

    @GetMapping(path = "/list")
    public List<TranslatorProfileResponseDTO> list() {
        List<TranslatorProfile> profile =  translatorProfileService.findAll();
        return profile.stream()
                .map(mapperResponse::mapToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping(path = "/read/{id}")
    public ResponseEntity<TranslatorProfileResponseDTO> read(@PathVariable("id") Long id) {
        Optional<TranslatorProfile> foundProfile = translatorProfileService.findOne(id);

        return foundProfile.map(TranslatorProfile -> {
            TranslatorProfileResponseDTO translatorProfileResponseDTO = mapperResponse.mapToDTO(TranslatorProfile);
            return new ResponseEntity<>(translatorProfileResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

}
