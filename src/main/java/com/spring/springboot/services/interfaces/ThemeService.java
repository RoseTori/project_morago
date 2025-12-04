package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.patches.ThemeRequestPatchDTO;
import com.spring.springboot.dto.responses.ThemeResponseDTO;
import com.spring.springboot.models.Theme;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ThemeService {
    Theme save(Theme theme);

    Page<ThemeResponseDTO> findAll(Pageable pageable);

    Optional<Theme> findOne(Long id);

    void delete(Long id);

    boolean isExists(Long id);

    Theme patchUpdateTheme(Long id, ThemeRequestPatchDTO patchDTO);
}
