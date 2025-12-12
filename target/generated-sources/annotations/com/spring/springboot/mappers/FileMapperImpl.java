package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.FileRequestDTO;
import com.spring.springboot.dto.responses.FileResponseDTO;
import com.spring.springboot.dto.updates.FileRequestUpdateDTO;
import com.spring.springboot.models.File;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:02:00+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class FileMapperImpl implements FileMapper {

    @Override
    public File toEntity(FileRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        File file = new File();

        return file;
    }

    @Override
    public File toEntity(FileRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        File file = new File();

        return file;
    }

    @Override
    public FileResponseDTO toResponseDTO(File file) {
        if ( file == null ) {
            return null;
        }

        FileResponseDTO fileResponseDTO = new FileResponseDTO();

        return fileResponseDTO;
    }
}
