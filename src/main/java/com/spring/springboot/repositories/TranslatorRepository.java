package com.spring.springboot.repositories;

import com.spring.springboot.models.TranslatorProfile;
import com.sun.java.accessibility.util.Translator;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TranslatorRepository extends JpaRepository<TranslatorProfile,Long> {
}
