package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.CategoryRequestDTO;
import com.spring.springboot.dto.updates.CategoryRequestUpdateDTO;
import com.spring.springboot.dto.responses.CategoryResponseDTO;
import com.spring.springboot.mappers.CategoryMapper;
import com.spring.springboot.models.Category;
import com.spring.springboot.services.interfaces.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.Optional;


@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @Operation(
            summary = "Create a new category",
            description = "Adds a new category (e.g., 'Medical', 'Legal' to the system.",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Category successfully created.",
                    content = @Content(schema = @Schema(implementation = CategoryResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMIN role."
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request body."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PostMapping(path = "/")
    public ResponseEntity<CategoryResponseDTO> create(@RequestBody CategoryRequestDTO categoryDTO) {

        Category category = categoryMapper.toEntity(categoryDTO);
        Category savedCategory = categoryService.save(category);

        CategoryResponseDTO responseDTO = categoryMapper.toResponseDTO(savedCategory);

        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(
            summary = "List all categories",
            description = "Returns a paginated list of all available categories. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list.",
                    content = @Content(schema = @Schema(implementation = CategoryResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized. Requires a valid token "
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping(path = "/")
    public ResponseEntity<Page<CategoryResponseDTO>> listCategories(Pageable pageable) {
        Page <CategoryResponseDTO> responseDTO = categoryService.findAll(pageable);

        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @Operation(
            summary = "Get category by ID",
            description = "Retrieves a specific category's details by its ID. Access: CLIENT, INTERPRETER, ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_CLIENT", "ROLE_INTERPRETER", "ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Category successfully retrieved.",
                    content = @Content(schema = @Schema(implementation = CategoryResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Category not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized. Requires a valid token."
            )
    })
    @PreAuthorize("hasAnyRole('CLIENT', 'INTERPRETER', 'ADMINISTRATOR')")
    @GetMapping(path = "/{id}")
    public ResponseEntity<CategoryResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Category> foundCategory = categoryService.findOne(id);

        return foundCategory.map(category -> {
            CategoryResponseDTO categoryResponseDTO = categoryMapper.toResponseDTO(category);
            return new ResponseEntity<>(categoryResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(
            summary = "Update an existing category",
            description = "Updates the details of an existing category. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Category successfully updated.",
                    content = @Content(schema = @Schema(implementation = CategoryResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Category not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request body."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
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

    @Operation(
            summary = "Delete a category",
            description = "Deletes a category permanently by ID. Access: ADMINISTRATOR",
            security = @SecurityRequirement(name = SECURITY_SCHEME_NAME, scopes = {"ROLE_ADMINISTRATOR"})
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Category successfully deleted (No Content)."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Category not found for the given ID."
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden. User must have the ADMINISTRATOR role."
            )
    })
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!categoryService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        categoryService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
