package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.dto.requests.UserRequestUpdateDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.models.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-02T17:19:47+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(UserRequestDTO userRequestDTO) {
        if ( userRequestDTO == null ) {
            return null;
        }

        User user = new User();

        return user;
    }

    @Override
    public User toEntity(UserRequestUpdateDTO userRequestUpdateDTO) {
        if ( userRequestUpdateDTO == null ) {
            return null;
        }

        User user = new User();

        return user;
    }

    @Override
    public UserResponeDTO toResponseDTO(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponeDTO userResponeDTO = new UserResponeDTO();

        return userResponeDTO;
    }
}
