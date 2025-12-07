package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.WithdrawalRequestDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.dto.updates.WithdrawalRequestUpdateDTO;
import com.spring.springboot.models.Withdrawal;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-07T21:01:56+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class WithdrawalMapperImpl implements WithdrawalMapper {

    @Override
    public Withdrawal toEntity(WithdrawalRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Withdrawal.WithdrawalBuilder withdrawal = Withdrawal.builder();

        withdrawal.accountNumber( dto.getAccountNumber() );
        withdrawal.accountHolder( dto.getAccountHolder() );
        withdrawal.nameOfBank( dto.getNameOfBank() );
        withdrawal.sum( dto.getSum() );
        withdrawal.status( dto.getStatus() );

        return withdrawal.build();
    }

    @Override
    public Withdrawal toEntity(WithdrawalRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Withdrawal.WithdrawalBuilder withdrawal = Withdrawal.builder();

        withdrawal.id( dto.getId() );
        withdrawal.accountNumber( dto.getAccountNumber() );
        withdrawal.accountHolder( dto.getAccountHolder() );
        withdrawal.nameOfBank( dto.getNameOfBank() );
        withdrawal.sum( dto.getSum() );
        withdrawal.status( dto.getStatus() );
        withdrawal.user( dto.getUser() );

        return withdrawal.build();
    }

    @Override
    public WithdrawalResponseDTO toResponseDTO(Withdrawal entity) {
        if ( entity == null ) {
            return null;
        }

        WithdrawalResponseDTO.WithdrawalResponseDTOBuilder withdrawalResponseDTO = WithdrawalResponseDTO.builder();

        withdrawalResponseDTO.id( entity.getId() );
        withdrawalResponseDTO.accountNumber( entity.getAccountNumber() );
        withdrawalResponseDTO.accountHolder( entity.getAccountHolder() );
        withdrawalResponseDTO.nameOfBank( entity.getNameOfBank() );
        withdrawalResponseDTO.sum( entity.getSum() );
        withdrawalResponseDTO.status( entity.getStatus() );
        withdrawalResponseDTO.user( entity.getUser() );

        return withdrawalResponseDTO.build();
    }
}
