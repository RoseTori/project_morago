package com.spring.springboot.mappers.impl;

import com.spring.springboot.dto.responses.UserProfileResponseDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.UserProfile;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserProfileResponseImpl implements Mapper<UserProfile, UserProfileResponseDTO> {
    ModelMapper modelMapper;

    public UserProfileResponseImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public UserProfileResponseDTO mapToDTO(UserProfile user) {
        return modelMapper.map(user, UserProfileResponseDTO.class);
    }

    @Override
    public UserProfile mapToEntity(UserProfileResponseDTO user) {
        return modelMapper.map(user, UserProfile.class);
    }
}
