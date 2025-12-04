package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.LanguageRequestDTO;
import com.spring.springboot.dto.updates.LanguageRequestUpdateDTO;
import com.spring.springboot.dto.responses.LanguageResponseDTO;
import com.spring.springboot.mappers.LanguageMapper;
import com.spring.springboot.models.Language;
import com.spring.springboot.services.interfaces.LanguageService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/languages")
public class LanguageController {

    private final LanguageService languageService;
    private final LanguageMapper languageMapper;

    public LanguageController(LanguageService languageService, LanguageMapper languageMapper) {
        this.languageService = languageService;
        this.languageMapper = languageMapper;
    }

    @PostMapping
    public ResponseEntity<LanguageResponseDTO> create(@RequestBody LanguageRequestDTO languageDTO) {
        Language language = languageMapper.toEntity(languageDTO);
        Language savedLanguage = languageService.save(language);
        LanguageResponseDTO responseDTO = languageMapper.toResponseDTO(savedLanguage);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping(path = "/")
    public ResponseEntity<Page<LanguageResponseDTO>> listLanguages(Pageable pageable) {
        Page <LanguageResponseDTO> responseDTO = languageService.findAll(pageable);

        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<LanguageResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Language> foundLanguage = languageService.findOne(id);

        return foundLanguage.map(language -> {
            LanguageResponseDTO languageResponseDTO = languageMapper.toResponseDTO(language);
            return new ResponseEntity<>(languageResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<LanguageResponseDTO> update(@PathVariable("id") Long id, @RequestBody LanguageRequestUpdateDTO languageDTO) {
        if (!languageService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        languageDTO.setId(id);
        Language incomingLanguage = languageMapper.toEntity(languageDTO);
        Language updatedLanguage = languageService.save(incomingLanguage);

        return new ResponseEntity<>(
                languageMapper.toResponseDTO(updatedLanguage),
                HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!languageService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        languageService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
