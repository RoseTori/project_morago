package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.responses.TranslatorLanguageResponseDTO;
import com.spring.springboot.mappers.TranslatorLanguageMapper;
import com.spring.springboot.models.TranslatorLanguage;
import com.spring.springboot.models.compositekeys.TranslatorLanguageId;
import com.spring.springboot.repositories.TranslatorLanguageRepository;
import com.spring.springboot.services.interfaces.TranslatorLanguageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TranslatorLanguageServiceImpl implements TranslatorLanguageService {
    TranslatorLanguageService translatorLanguageService;
    TranslatorLanguageMapper translatorLanguageMapper;
    TranslatorLanguageRepository translatorLanguageRepository;

    @Override
    public TranslatorLanguage save(TranslatorLanguage translatorLanguage) {
        return translatorLanguageService.save(translatorLanguage);
    }

    @Override
    public Page<TranslatorLanguageResponseDTO> findAll(Pageable pageable) {
        Page<TranslatorLanguage> translatorLanguages = translatorLanguageRepository.findAll(pageable);
        return translatorLanguages.map(translatorLanguageMapper::toResponseDTO);
    }

    @Override
    public Optional<TranslatorLanguage> findOne(TranslatorLanguageId id) {
        return translatorLanguageRepository.findById(id);
    }

    @Override
    public boolean isExists(TranslatorLanguageId id) {
        return  translatorLanguageRepository.existsById(id);
    }

    @Override
    public void delete(TranslatorLanguageId id) {
        translatorLanguageRepository.deleteById(id);
    }


}
