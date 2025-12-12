package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.responses.LanguageResponseDTO;
import com.spring.springboot.mappers.LanguageMapper;
import com.spring.springboot.models.Language;
import com.spring.springboot.repositories.LanguageRepository;
import com.spring.springboot.services.interfaces.LanguageService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class LanguageServiceImpl implements LanguageService {

    private final LanguageRepository languageRepository;
    private final LanguageMapper languageMapper;

    public LanguageServiceImpl(LanguageRepository languageRepository, LanguageMapper languageMapper) {
        this.languageRepository = languageRepository;
        this.languageMapper = languageMapper;
    }

    @Override
    public Language save(Language language) {
        if(language.getCreatedAt() == null) {
            language.setCreatedAt(LocalDateTime.now());
        }
        return languageRepository.save(language);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LanguageResponseDTO> findAll(Pageable pageable) {
        Page<Language> languagePage = languageRepository.findAll(pageable);

        return languagePage.map(languageMapper::toResponseDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Language> findOne(Long id) {
        return languageRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        languageRepository.deleteById(id);
    }

    @Override
    public boolean isExists(Long id) {
        return languageRepository.existsById(id);
    }
}
