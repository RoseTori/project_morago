package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.WithdrawalRequestDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.dto.updates.WithdrawalRequestUpdateDTO;
import com.spring.springboot.models.Withdrawal;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:01:59+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class WithdrawalMapperImpl implements WithdrawalMapper {

    @Override
    public Withdrawal toEntity(WithdrawalRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Withdrawal withdrawal = new Withdrawal();

        return withdrawal;
    }

    @Override
    public Withdrawal toEntity(WithdrawalRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Withdrawal withdrawal = new Withdrawal();

        return withdrawal;
    }

    @Override
    public WithdrawalResponseDTO toResponseDTO(Withdrawal entity) {
        if ( entity == null ) {
            return null;
        }

        WithdrawalResponseDTO withdrawalResponseDTO = new WithdrawalResponseDTO();

        return withdrawalResponseDTO;
    }
}
