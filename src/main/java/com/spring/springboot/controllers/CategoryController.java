package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.CategoryRequestDTO;
import com.spring.springboot.dto.requests.CategoryRequestUpdateDTO;
import com.spring.springboot.dto.responses.CategoryResponseDTO;
import com.spring.springboot.mappers.CategoryMapper;
import com.spring.springboot.models.Category;
import com.spring.springboot.services.interfaces.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.Optional;


@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    public CategoryController(CategoryService categoryService, CategoryMapper categoryMapper) {
        this.categoryService = categoryService;
        this.categoryMapper = categoryMapper;
    }

    @PostMapping(path = "/")
    public ResponseEntity<CategoryResponseDTO> create(@RequestBody CategoryRequestDTO categoryDTO) {

        Category category = categoryMapper.toEntity(categoryDTO);
        Category savedCategory = categoryService.save(category);

        CategoryResponseDTO responseDTO = categoryMapper.toResponseDTO(savedCategory);

        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping(path = "/")
    public ResponseEntity<Page<CategoryResponseDTO>> listCategories(Pageable pageable) {
        Page <CategoryResponseDTO> responseDTO = categoryService.findAll(pageable);

        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<CategoryResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Category> foundCategory = categoryService.findOne(id);

        return foundCategory.map(category -> {
            CategoryResponseDTO categoryResponseDTO = categoryMapper.toResponseDTO(category);
            return new ResponseEntity<>(categoryResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<CategoryResponseDTO> update(@PathVariable("id") Long id, @RequestBody CategoryRequestUpdateDTO categoryDTO) {
        if (!categoryService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        categoryDTO.setId(id);

        Category incomingCategory = categoryMapper.toEntity(categoryDTO);
        Category updatedCategory = categoryService.save(incomingCategory);

        return new ResponseEntity<>(
                categoryMapper.toResponseDTO(updatedCategory),
                HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!categoryService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        categoryService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
