package com.spring.springboot.repositories;

import com.spring.springboot.models.TranslatorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TranslatorProfileRepository extends JpaRepository<TranslatorProfile,Long> {

}
