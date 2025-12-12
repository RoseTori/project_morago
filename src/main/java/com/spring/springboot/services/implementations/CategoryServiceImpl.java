package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.responses.CategoryResponseDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.mappers.CategoryMapper;
import com.spring.springboot.models.Category;
import com.spring.springboot.models.User;
import com.spring.springboot.repositories.CategoryRepository;
import com.spring.springboot.services.interfaces.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryMapper categoryMapper;
    private final CategoryRepository categoryRepository;

    public  CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Override
    public Category save(Category category) {
        if(category.getCreatedAt() == null) {
            category.setCreatedAt(LocalDateTime.now());
        }
        return categoryRepository.save(category);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CategoryResponseDTO> findAll(Pageable pageable) {
        Page<Category> userPage = categoryRepository.findAll(pageable);

        return userPage.map(categoryMapper::toResponseDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Category> findOne(Long id) {
        return categoryRepository.findById(id);
    }

    @Override
    public boolean isExists(Long id) {
        return categoryRepository.existsById(id);
    }

    @Override
    public void  delete(Long id) {
        categoryRepository.deleteById(id);
    }
}
