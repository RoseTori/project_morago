package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.FileRequestDTO;
import com.spring.springboot.dto.requests.FileRequestUpdateDTO;
import com.spring.springboot.dto.responses.FileResponseDTO;
import com.spring.springboot.mappers.FileMapper;
import com.spring.springboot.models.File;
import com.spring.springboot.services.interfaces.FileService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/files")
public class FileController {
    private FileService fileService;
    private FileMapper fileMapper;

    public  FileController(FileService fileService, FileMapper fileMapper) {
        this.fileService = fileService;
        this.fileMapper = fileMapper;
    }

    @PostMapping(path = "/")
    public ResponseEntity<FileResponseDTO> save(@RequestBody FileRequestDTO fileRequestDTO) {
        File file = fileMapper.toEntity(fileRequestDTO);
        File savedFile = fileService.save(file);
        FileResponseDTO responseDTo = fileMapper.toResponseDTO(savedFile);
        return new ResponseEntity<>(responseDTo, HttpStatus.CREATED);
    }

    @GetMapping(path = "/")
    public ResponseEntity<Page<FileResponseDTO>> listFiles(Pageable pageable) {
        Page <FileResponseDTO> page = fileService.findAll(pageable);

        return new ResponseEntity<>(page, HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<FileResponseDTO> read(@PathVariable("id") Long id) {
        Optional<File> foundFile = fileService.findOne(id);

        return foundFile.map(file -> {
            FileResponseDTO fileResponseDTO = fileMapper.toResponseDTO(file);
            return new ResponseEntity<>(fileResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<FileResponseDTO> update(@PathVariable("id") Long id, @RequestBody FileRequestUpdateDTO fileDTO) {
        if(fileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        fileDTO.setId(id);
        File incomingFile = fileMapper.toEntity(fileDTO);
        File savedFile = fileService.save(incomingFile);

        return new ResponseEntity<>(fileMapper.toResponseDTO(savedFile), HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
       if(!fileService.isExists(id)) {
           return new ResponseEntity<>(HttpStatus.NOT_FOUND);
       }
       fileService.delete(id);
       return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
