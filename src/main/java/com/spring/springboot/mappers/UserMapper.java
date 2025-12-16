package com.spring.springboot.mappers;

import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.models.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UserMapper {

    UserResponeDTO toResponseDTO(User user);
}