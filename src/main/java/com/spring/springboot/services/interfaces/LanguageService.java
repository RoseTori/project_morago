package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.responses.LanguageResponseDTO;
import com.spring.springboot.models.Language;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface LanguageService {

    Language save(Language language);

    Optional<Language> findOne(Long id);

    Page<LanguageResponseDTO> findAll(Pageable page);

    boolean isExists(Long id);

    void delete(Long id);


}
