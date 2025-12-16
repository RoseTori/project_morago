package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.dto.updates.UserRequestUpdateDTO;
import com.spring.springboot.models.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UserMapper {

    User toEntity (UserRequestDTO dto);

    User toEntity (UserRequestUpdateDTO dto);

    UserResponeDTO toResponseDTO(User user);
}