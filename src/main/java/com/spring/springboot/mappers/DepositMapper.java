package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.DepositRequestDTO;
import com.spring.springboot.dto.responses.DepositResponseDTO;
import com.spring.springboot.dto.updates.DepositRequestUpdateDTO;
import com.spring.springboot.models.Deposit;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DepositMapper {

    Deposit toEntity(DepositRequestDTO dto);

    Deposit toEntity(DepositRequestUpdateDTO dto);

    DepositResponseDTO toResponseDTO(Deposit entity);
}