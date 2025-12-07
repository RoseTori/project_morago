package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.FileRequestDTO;
import com.spring.springboot.dto.responses.FileResponseDTO;
import com.spring.springboot.dto.updates.FileRequestUpdateDTO;
import com.spring.springboot.models.File;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-03T21:06:19+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class FileMapperImpl implements FileMapper {

    @Override
    public File toEntity(FileRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        File.FileBuilder file = File.builder();

        file.originalTitle( dto.getOriginalTitle() );
        file.path( dto.getPath() );
        file.type( dto.getType() );

        return file.build();
    }

    @Override
    public File toEntity(FileRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        File.FileBuilder file = File.builder();

        file.id( dto.getId() );
        file.originalTitle( dto.getOriginalTitle() );
        file.path( dto.getPath() );
        file.type( dto.getType() );

        return file.build();
    }

    @Override
    public FileResponseDTO toResponseDTO(File file) {
        if ( file == null ) {
            return null;
        }

        FileResponseDTO.FileResponseDTOBuilder fileResponseDTO = FileResponseDTO.builder();

        fileResponseDTO.id( file.getId() );
        fileResponseDTO.originalTitle( file.getOriginalTitle() );
        fileResponseDTO.path( file.getPath() );
        fileResponseDTO.type( file.getType() );

        return fileResponseDTO.build();
    }
}
