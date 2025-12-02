package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.UserProfileRequestDTO;
import com.spring.springboot.dto.requests.UserProfileRequestUpdateDTO;
import com.spring.springboot.dto.responses.UserProfileResponseDTO;
import com.spring.springboot.models.UserProfile;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserProfileMapper {

    UserProfile toEntity(UserProfileRequestDTO profile);

    UserProfile toEntity(UserProfileRequestUpdateDTO profile);

    UserProfileResponseDTO toResponseDTO(UserProfile userProfile);
}
