package com.spring.springboot.services.interfaces;

import com.spring.springboot.models.TranslatorProfile;

import java.util.List;
import java.util.Optional;

public interface TranslatorProfileService {
    TranslatorProfile save(TranslatorProfile translatorProfile);

    List<TranslatorProfile> findAll();

    Optional<TranslatorProfile> findOne(Long id);

    boolean isExists(Long id);


    void delete(Long id);
}
