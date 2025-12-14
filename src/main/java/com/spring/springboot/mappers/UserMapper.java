package com.spring.springboot.mappers;


import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.dto.updates.UserRequestUpdateDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.models.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    default User toEntity(UserRequestDTO userRequestDTO) {
        return null;
    }

    default User toEntity(UserRequestUpdateDTO userRequestUpdateDTO) {
        return null;
    }

    UserResponeDTO toResponseDTO(User user);
}
