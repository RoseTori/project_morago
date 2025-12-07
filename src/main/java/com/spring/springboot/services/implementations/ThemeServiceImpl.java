package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.patches.ThemeRequestPatchDTO;
import com.spring.springboot.dto.responses.ThemeResponseDTO;
import com.spring.springboot.mappers.ThemeMapper;
import com.spring.springboot.models.Category;
import com.spring.springboot.models.File;
import com.spring.springboot.models.Theme;
import com.spring.springboot.repositories.CategoryRepository;
import com.spring.springboot.repositories.FileRepository;
import com.spring.springboot.repositories.ThemeRepository;
import com.spring.springboot.services.interfaces.ThemeService;
import lombok.RequiredArgsConstructor;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ThemeServiceImpl implements ThemeService {
    private final ThemeRepository themeRepository;
    private final FileRepository fileRepository;
    private final CategoryRepository categoryRepository;
    private final ThemeMapper themeMapper;

    @Override
    public Theme save(Theme theme) {
        if (theme.getCreatedAt() == null) {
            theme.setCreatedAt(LocalDateTime.now());
        }

        return themeRepository.save(theme);
    }

    @Override
    public Page<ThemeResponseDTO> findAll(Pageable pageable) {
        Page<Theme> themePage = themeRepository.findAll(pageable);
        return themePage.map(themeMapper::toResponseDTO);
    }

    @Override
    public Optional<Theme> findOne(Long id) {
        return themeRepository.findById(id);
    }

    @Override
    public boolean isExists (Long id) {
        return themeRepository.existsById(id);
    }

    @Override
    public void delete (Long id) {
        themeRepository.deleteById(id);
    }

    @Transactional
    @Override
    public Theme patchUpdateTheme(Long id, ThemeRequestPatchDTO patchDTO) {
        Theme existingTheme = themeRepository.findById(id)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Theme not found with ID: " + id));
        themeMapper.updateThemeFromPatchDTO(patchDTO, existingTheme);
        existingTheme.setUpdatedAt(LocalDateTime.now());
        return themeRepository.save(existingTheme);
    }
}
