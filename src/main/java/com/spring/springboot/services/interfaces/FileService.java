package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.responses.FileResponseDTO;
import com.spring.springboot.models.File;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface FileService {
    File save(File file);

    Page<FileResponseDTO> findAll(Pageable pageable);

    Optional<File> findOne(Long id);

    void delete(Long id);

    boolean isExists(Long id);
}
