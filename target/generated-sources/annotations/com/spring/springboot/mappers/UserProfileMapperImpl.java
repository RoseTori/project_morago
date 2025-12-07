package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.UserProfileRequestDTO;
import com.spring.springboot.dto.responses.UserProfileResponseDTO;
import com.spring.springboot.dto.updates.UserProfileRequestUpdateDTO;
import com.spring.springboot.models.UserProfile;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-03T21:06:19+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class UserProfileMapperImpl implements UserProfileMapper {

    @Override
    public UserProfile toEntity(UserProfileRequestDTO profile) {
        if ( profile == null ) {
            return null;
        }

        UserProfile.UserProfileBuilder userProfile = UserProfile.builder();

        userProfile.isFreeCallMade( profile.getIsFreeCallMade() );

        return userProfile.build();
    }

    @Override
    public UserProfile toEntity(UserProfileRequestUpdateDTO profile) {
        if ( profile == null ) {
            return null;
        }

        UserProfile.UserProfileBuilder userProfile = UserProfile.builder();

        userProfile.id( profile.getId() );
        userProfile.isFreeCallMade( profile.getIsFreeCallMade() );

        return userProfile.build();
    }

    @Override
    public UserProfileResponseDTO toResponseDTO(UserProfile userProfile) {
        if ( userProfile == null ) {
            return null;
        }

        UserProfileResponseDTO.UserProfileResponseDTOBuilder userProfileResponseDTO = UserProfileResponseDTO.builder();

        userProfileResponseDTO.id( userProfile.getId() );
        userProfileResponseDTO.isFreeCallMade( userProfile.getIsFreeCallMade() );

        return userProfileResponseDTO.build();
    }
}
