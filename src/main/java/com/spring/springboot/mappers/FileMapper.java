package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.FileRequestDTO;
import com.spring.springboot.dto.requests.FileRequestUpdateDTO;
import com.spring.springboot.dto.responses.FileResponseDTO;
import com.spring.springboot.models.File;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FileMapper {

    File toEntity(FileRequestDTO dto);

    File toEntity(FileRequestUpdateDTO dto);

    FileResponseDTO toResponseDTO(File file);
}
