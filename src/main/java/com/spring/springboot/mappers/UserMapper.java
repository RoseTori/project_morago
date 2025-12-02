package com.spring.springboot.mappers;


import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.dto.requests.UserRequestUpdateDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.models.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(UserRequestDTO userRequestDTO);

    User toEntity(UserRequestUpdateDTO userRequestUpdateDTO);

    UserResponeDTO toResponseDTO(User user);
}
