package com.spring.springboot.repositories;

import com.spring.springboot.models.Theme;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ThemeRepository extends JpaRepository<Theme, Long> { }
