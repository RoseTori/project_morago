package com.spring.springboot.services.implementations;

import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.repositories.TranslatorProfileRepository;
import com.spring.springboot.services.interfaces.TranslatorProfileService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class TranslatorProfileServiceImpl implements TranslatorProfileService {

    TranslatorProfileRepository translatorProfileRepository;

    public TranslatorProfileServiceImpl(TranslatorProfileRepository translatorProfileRepository) {
        this.translatorProfileRepository = translatorProfileRepository;
    }

    @Override
    public TranslatorProfile save(TranslatorProfile profile) {
        if (profile.getCreatedAt() == null) {
            profile.setCreatedAt(LocalDateTime.now());
        }

        return translatorProfileRepository.save(profile);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TranslatorProfile> findAll() {
        return StreamSupport.stream(translatorProfileRepository
                .findAll()
                .spliterator(),
                false)
                .collect(Collectors.toList());

    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TranslatorProfile> findOne(Long id) {
        return translatorProfileRepository.findById(id);
    }

    @Override
    public boolean isExists(Long id) {
        return translatorProfileRepository.existsById(id);
    }

    @Override
    public void delete(Long id) {
        translatorProfileRepository.deleteById(id);
    }
}
