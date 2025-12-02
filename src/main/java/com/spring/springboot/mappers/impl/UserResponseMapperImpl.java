package com.spring.springboot.mappers.impl;

import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserResponseMapperImpl implements Mapper<User, UserResponeDTO> {

    private ModelMapper modelMapper;

    public UserResponseMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public UserResponeDTO mapToDTO(User user) {
        return modelMapper.map(user, UserResponeDTO.class);
    }

    @Override
    public User mapToEntity(UserResponeDTO user) {
        return modelMapper.map(user, User.class);
    }
}
