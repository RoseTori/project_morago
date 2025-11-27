package com.spring.springboot.mappers.impl;

import com.spring.springboot.dto.UserRequestDTO;
import com.spring.springboot.dto.UserRequestUpdateDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserRequestUpdateMapperImpl implements Mapper<User, UserRequestUpdateDTO> {

    private ModelMapper modelMapper;

    public UserRequestUpdateMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public UserRequestUpdateDTO mapToDTO(User user) {
        return modelMapper.map(user, UserRequestUpdateDTO.class);
    }

    @Override
    public User mapToEntity(UserRequestUpdateDTO user) {
        return modelMapper.map(user, User.class);
    }

}
