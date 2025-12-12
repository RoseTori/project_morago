package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.DepositRequestDTO;
import com.spring.springboot.dto.responses.DepositResponseDTO;
import com.spring.springboot.dto.updates.DepositRequestUpdateDTO;
import com.spring.springboot.models.Deposit;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:02:00+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class DepositMapperImpl implements DepositMapper {

    @Override
    public Deposit toEntity(DepositRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Deposit deposit = new Deposit();

        return deposit;
    }

    @Override
    public Deposit toEntity(DepositRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Deposit deposit = new Deposit();

        return deposit;
    }

    @Override
    public DepositResponseDTO toResponseDTO(Deposit entity) {
        if ( entity == null ) {
            return null;
        }

        DepositResponseDTO depositResponseDTO = new DepositResponseDTO();

        return depositResponseDTO;
    }
}
