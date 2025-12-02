package com.spring.springboot.mappers.impl;

import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserRequestMapperImpl implements Mapper<User, UserRequestDTO> {

    private ModelMapper modelMapper;

    public UserRequestMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public UserRequestDTO mapToDTO(User user) {
        return modelMapper.map(user, UserRequestDTO.class);
    }

    @Override
    public User mapToEntity(UserRequestDTO user) {
        return modelMapper.map(user, User.class);
    }
}
