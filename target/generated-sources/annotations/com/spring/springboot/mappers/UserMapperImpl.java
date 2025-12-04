package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.dto.updates.UserRequestUpdateDTO;
import com.spring.springboot.models.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-03T21:06:19+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(UserRequestDTO userRequestDTO) {
        if ( userRequestDTO == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.email( userRequestDTO.getEmail() );
        user.phone( userRequestDTO.getPhone() );
        user.password( userRequestDTO.getPassword() );
        user.firstName( userRequestDTO.getFirstName() );
        user.lastName( userRequestDTO.getLastName() );

        return user.build();
    }

    @Override
    public User toEntity(UserRequestUpdateDTO userRequestUpdateDTO) {
        if ( userRequestUpdateDTO == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.id( userRequestUpdateDTO.getId() );
        user.email( userRequestUpdateDTO.getEmail() );
        user.phone( userRequestUpdateDTO.getPhone() );
        user.firstName( userRequestUpdateDTO.getFirstName() );
        user.lastName( userRequestUpdateDTO.getLastName() );

        return user.build();
    }

    @Override
    public UserResponeDTO toResponseDTO(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponeDTO.UserResponeDTOBuilder userResponeDTO = UserResponeDTO.builder();

        userResponeDTO.id( user.getId() );
        userResponeDTO.email( user.getEmail() );
        userResponeDTO.phone( user.getPhone() );
        userResponeDTO.password( user.getPassword() );
        userResponeDTO.firstName( user.getFirstName() );
        userResponeDTO.lastName( user.getLastName() );
        userResponeDTO.balance( user.getBalance() );
        userResponeDTO.ratings( user.getRatings() );
        userResponeDTO.totalRatings( user.getTotalRatings() );
        userResponeDTO.isActive( user.getIsActive() );
        userResponeDTO.isDebtor( user.getIsDebtor() );
        userResponeDTO.translatorProfile( user.getTranslatorProfile() );
        userResponeDTO.userProfile( user.getUserProfile() );

        return userResponeDTO.build();
    }
}
