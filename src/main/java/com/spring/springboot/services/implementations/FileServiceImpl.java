package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.responses.FileResponseDTO;
import com.spring.springboot.mappers.FileMapper;
import com.spring.springboot.models.File;
import com.spring.springboot.repositories.FileRepository;
import com.spring.springboot.services.interfaces.FileService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class FileServiceImpl implements FileService {

    private final FileRepository fileRepository;
    private final FileMapper fileMapper;

    public FileServiceImpl(FileRepository fileRepository, FileMapper fileMapper) {
        this.fileRepository = fileRepository;
        this.fileMapper = fileMapper;
    }

    @Override
    public File save(File file) {
        if(file.getCreatedAt() == null) {
            file.setCreatedAt(LocalDateTime.now());
        }
        return fileRepository.save(file);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<FileResponseDTO> findAll(Pageable pageable) {
        Page<File> files = fileRepository.findAll(pageable);

        return files.map(fileMapper::toResponseDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<File> findOne(Long id) {
        return fileRepository.findById(id);
    }

    @Override
    public boolean isExists(Long id) {
        return fileRepository.existsById(id);
    }

    @Override
    public void delete(Long id) {
        fileRepository.deleteById(id);
    }
}
