package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.responses.CategoryResponseDTO;
import com.spring.springboot.models.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface CategoryService {

    Category save(Category category);

    Page<CategoryResponseDTO> findAll(Pageable pageable);

    Optional<Category> findOne(Long id);

    boolean isExists(Long id);

    void delete(Long id);
}
