package com.spring.springboot.repositories;

import com.spring.springboot.models.TranslatorLanguage;
import com.spring.springboot.models.compositekeys.TranslatorLanguageId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TranslatorLanguageRepository extends JpaRepository<TranslatorLanguage, TranslatorLanguageId> {
}
