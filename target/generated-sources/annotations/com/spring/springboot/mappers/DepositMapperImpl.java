package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.DepositRequestDTO;
import com.spring.springboot.dto.responses.DepositResponseDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.dto.updates.DepositRequestUpdateDTO;
import com.spring.springboot.models.Deposit;
import com.spring.springboot.models.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-07T21:01:56+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class DepositMapperImpl implements DepositMapper {

    @Override
    public Deposit toEntity(DepositRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Deposit.DepositBuilder deposit = Deposit.builder();

        deposit.accountHodler( dto.getAccountHodler() );
        deposit.nameOfBank( dto.getNameOfBank() );
        deposit.won( dto.getWon() );
        deposit.status( dto.getStatus() );

        return deposit.build();
    }

    @Override
    public Deposit toEntity(DepositRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Deposit.DepositBuilder deposit = Deposit.builder();

        deposit.id( dto.getId() );
        deposit.accountHodler( dto.getAccountHodler() );
        deposit.nameOfBank( dto.getNameOfBank() );
        deposit.won( dto.getWon() );
        deposit.status( dto.getStatus() );

        return deposit.build();
    }

    @Override
    public DepositResponseDTO toResponseDTO(Deposit entity) {
        if ( entity == null ) {
            return null;
        }

        DepositResponseDTO.DepositResponseDTOBuilder depositResponseDTO = DepositResponseDTO.builder();

        depositResponseDTO.accountHodler( entity.getAccountHodler() );
        depositResponseDTO.nameOfBank( entity.getNameOfBank() );
        depositResponseDTO.won( entity.getWon() );
        depositResponseDTO.status( entity.getStatus() );
        depositResponseDTO.user( userToUserResponeDTO( entity.getUser() ) );

        return depositResponseDTO.build();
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
