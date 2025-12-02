package com.spring.springboot.services;

import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.repositories.TranslatorProfileRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Transactional
public class TranslatorProfileServiceImpl implements TranslatorProfileService {

    @Autowired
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
    public List<TranslatorProfile> findAll() {
        return StreamSupport.stream(translatorProfileRepository
                .findAll()
                .spliterator(),
                false)
                .collect(Collectors.toList());

    }

    @Override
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
