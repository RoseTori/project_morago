package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.WithdrawalRequestDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.dto.updates.WithdrawalRequestUpdateDTO;
import com.spring.springboot.models.Withdrawal;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface WithdrawalMapper {

    Withdrawal toEntity(WithdrawalRequestDTO dto);

    Withdrawal toEntity(WithdrawalRequestUpdateDTO dto);

    WithdrawalResponseDTO toResponseDTO(Withdrawal entity);


}
