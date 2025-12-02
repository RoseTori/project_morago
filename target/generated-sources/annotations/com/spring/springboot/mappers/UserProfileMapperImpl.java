package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.UserProfileRequestDTO;
import com.spring.springboot.dto.requests.UserProfileRequestUpdateDTO;
import com.spring.springboot.dto.responses.UserProfileResponseDTO;
import com.spring.springboot.models.UserProfile;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-02T17:19:47+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class UserProfileMapperImpl implements UserProfileMapper {

    @Override
    public UserProfile toEntity(UserProfileRequestDTO profile) {
        if ( profile == null ) {
            return null;
        }

        UserProfile userProfile = new UserProfile();

        return userProfile;
    }

    @Override
    public UserProfile toEntity(UserProfileRequestUpdateDTO profile) {
        if ( profile == null ) {
            return null;
        }

        UserProfile userProfile = new UserProfile();

        return userProfile;
    }

    @Override
    public UserProfileResponseDTO toResponseDTO(UserProfile userProfile) {
        if ( userProfile == null ) {
            return null;
        }

        UserProfileResponseDTO userProfileResponseDTO = new UserProfileResponseDTO();

        return userProfileResponseDTO;
    }
}
