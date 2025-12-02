package com.spring.springboot.mappers.impl;

import com.spring.springboot.dto.requests.UserProfileRequestDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.UserProfile;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserProfileRequestDTOImpl implements Mapper<UserProfile, UserProfileRequestDTO> {

    ModelMapper modelMapper;

    public UserProfileRequestDTOImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public UserProfileRequestDTO mapToDTO(UserProfile user) {
        return modelMapper.map(user, UserProfileRequestDTO.class);
    }

    @Override
    public UserProfile mapToEntity(UserProfileRequestDTO user) {
        return modelMapper.map(user, UserProfile.class);
    }
}
