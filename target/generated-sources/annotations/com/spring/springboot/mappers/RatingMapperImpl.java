package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.RatingRequestDTO;
import com.spring.springboot.dto.responses.RatingResponseDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.dto.updates.RatingRequestUpdateDTO;
import com.spring.springboot.models.Rating;
import com.spring.springboot.models.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-07T21:01:56+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class RatingMapperImpl implements RatingMapper {

    @Override
    public Rating toEntity(RatingRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Rating.RatingBuilder rating = Rating.builder();

        rating.id( dto.getId() );
        rating.grade( dto.getGrade() );

        return rating.build();
    }

    @Override
    public RatingResponseDTO toResponseDTO(Rating entity) {
        if ( entity == null ) {
            return null;
        }

        RatingResponseDTO.RatingResponseDTOBuilder ratingResponseDTO = RatingResponseDTO.builder();

        ratingResponseDTO.id( entity.getId() );
        ratingResponseDTO.grade( entity.getGrade() );
        ratingResponseDTO.rater( userToUserResponeDTO( entity.getRater() ) );
        ratingResponseDTO.rated( userToUserResponeDTO( entity.getRated() ) );
        ratingResponseDTO.createdAt( entity.getCreatedAt() );
        ratingResponseDTO.updatedAt( entity.getUpdatedAt() );

        return ratingResponseDTO.build();
    }

    @Override
    public Rating toEntity(RatingRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Rating.RatingBuilder rating = Rating.builder();

        rating.grade( dto.getGrade() );

        return rating.build();
    }

    protected UserResponeDTO userToUserResponeDTO(User user) {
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
