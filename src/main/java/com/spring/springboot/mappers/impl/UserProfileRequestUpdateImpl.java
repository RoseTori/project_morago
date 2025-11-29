package com.spring.springboot.mappers.impl;

import com.spring.springboot.dto.UserProfileRequestUpdateDTO;
import com.spring.springboot.dto.UserProfileResponseDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.UserProfile;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserProfileRequestUpdateImpl implements Mapper<UserProfile, UserProfileRequestUpdateDTO> {

    ModelMapper modelMapper;

    public UserProfileRequestUpdateImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public UserProfileRequestUpdateDTO mapToDTO(UserProfile user) {
        return modelMapper.map(user, UserProfileRequestUpdateDTO.class);
    }

    @Override
    public UserProfile mapToEntity(UserProfileRequestUpdateDTO user) {
        return modelMapper.map(user, UserProfile.class);
    }
}
