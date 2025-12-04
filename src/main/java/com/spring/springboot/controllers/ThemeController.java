package com.spring.springboot.controllers;

import com.spring.springboot.dto.patches.ThemeRequestPatchDTO;
import com.spring.springboot.dto.requests.ThemeRequestDTO;
import com.spring.springboot.dto.responses.ThemeResponseDTO;
import com.spring.springboot.dto.updates.ThemeRequestUpdateDTO;
import com.spring.springboot.mappers.ThemeMapper;
import com.spring.springboot.models.Theme;
import com.spring.springboot.services.interfaces.ThemeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/themes")
public class ThemeController {
    ThemeService themeService;
    ThemeMapper themeMapper;

    public ThemeController(ThemeService themeService, ThemeMapper themeMapper) {
        this.themeService = themeService;
        this.themeMapper = themeMapper;
    }

    @PostMapping(path = "/")
    public ResponseEntity<ThemeResponseDTO> create(@RequestBody ThemeRequestDTO themeRequestDTO) {
        Theme theme =  themeMapper.toEntity(themeRequestDTO);
        Theme savedTheme = themeService.save(theme);
        ThemeResponseDTO responseDTO = themeMapper.toResponseDTO(savedTheme);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping(path = "/")
    public ResponseEntity<Page<ThemeResponseDTO>> listThemes(Pageable pageable) {
        Page<ThemeResponseDTO> themeDTO = themeService.findAll(pageable);
        return new ResponseEntity<>(themeDTO, HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<ThemeResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Theme> foundTheme =  themeService.findOne(id);

        return foundTheme.map(language -> {
            ThemeResponseDTO themeResponseDTO = themeMapper.toResponseDTO(language);
            return new ResponseEntity<>(themeResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping
    public ResponseEntity<ThemeResponseDTO> update(@PathVariable("id") Long id ,@RequestBody ThemeRequestUpdateDTO themeDTO) {
        if(themeService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        themeDTO.setId(id);
        Theme incomingTheme = themeMapper.toEntity(themeDTO);
        Theme savedTheme = themeService.save(incomingTheme);

        return new ResponseEntity<>(themeMapper.toResponseDTO(savedTheme), HttpStatus.OK);
    }

    @PatchMapping(path = "/{id}")
    public ResponseEntity<ThemeResponseDTO> patchUpdate(@PathVariable("id") Long id, @RequestBody ThemeRequestPatchDTO patchDTO) {
        if (!themeService.findOne(id).isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Theme updatedTheme = themeService.patchUpdateTheme(id, patchDTO);

        return new ResponseEntity<>(themeMapper.toResponseDTO(updatedTheme), HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if(!themeService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        themeService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
