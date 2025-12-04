package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.responses.TranslatorLanguageResponseDTO;
import com.spring.springboot.models.TranslatorLanguage;
import com.spring.springboot.models.compositekeys.TranslatorLanguageId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface TranslatorLanguageService {
    TranslatorLanguage save(TranslatorLanguage translatorLanguage);

    Page<TranslatorLanguageResponseDTO> findAll(Pageable pageable);

    Optional<TranslatorLanguage> findOne(TranslatorLanguageId id);

    boolean isExists(TranslatorLanguageId translatorLanguageId);

    void delete(TranslatorLanguageId translatorLanguageId);

}
