package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.TranslatorLanguageRequestDTO;
import com.spring.springboot.dto.responses.TranslatorLanguageResponseDTO;
import com.spring.springboot.mappers.TranslatorLanguageMapper;
import com.spring.springboot.models.TranslatorLanguage;
import com.spring.springboot.models.compositekeys.TranslatorLanguageId;
import com.spring.springboot.services.interfaces.TranslatorLanguageService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/translator-languages")
public class TranslatorLanguageController {

    private final TranslatorLanguageService translatorLanguageService;
    private final TranslatorLanguageMapper translatorLanguageMapper;

    public TranslatorLanguageController(TranslatorLanguageService translatorLanguageService,
                                        TranslatorLanguageMapper translatorLanguageMapper) {
        this.translatorLanguageService = translatorLanguageService;
        this.translatorLanguageMapper = translatorLanguageMapper;
    }

    @PostMapping
    public ResponseEntity<TranslatorLanguageResponseDTO> create(
            @RequestBody TranslatorLanguageRequestDTO requestDTO) {

        TranslatorLanguage entityToSave = translatorLanguageMapper.toEntity(requestDTO);
        TranslatorLanguage savedEntity = translatorLanguageService.save(entityToSave);

        TranslatorLanguageResponseDTO responseDTO = translatorLanguageMapper.toResponseDTO(savedEntity);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<TranslatorLanguageResponseDTO>> list(Pageable pageable) {
        Page<TranslatorLanguageResponseDTO> page = translatorLanguageService.findAll(pageable);
        return new ResponseEntity<>(page, HttpStatus.OK);
    }

    @GetMapping(path = "/{translatorId}/{languageId}")
    public ResponseEntity<TranslatorLanguageResponseDTO> read(
            @PathVariable("translatorId") Long translatorId,
            @PathVariable("languageId") Long languageId) {

        TranslatorLanguageId id = new TranslatorLanguageId();
        id.setTranslatorId(translatorId);
        id.setLanguageId(languageId);

        Optional<TranslatorLanguage> foundEntity = translatorLanguageService.findOne(id);

        return foundEntity.map(entity -> {
            TranslatorLanguageResponseDTO responseDTO = translatorLanguageMapper.toResponseDTO(entity);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @DeleteMapping(path = "/{translatorId}/{languageId}")
    public ResponseEntity<Void> delete(
            @PathVariable("translatorId") Long translatorId,
            @PathVariable("languageId") Long languageId) {

        TranslatorLanguageId id = new TranslatorLanguageId();
        id.setTranslatorId(translatorId);
        id.setLanguageId(languageId);

        if (!translatorLanguageService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        translatorLanguageService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    }
