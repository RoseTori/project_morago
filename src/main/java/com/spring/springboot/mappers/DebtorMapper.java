package com.spring.springboot.mappers;

import com.spring.springboot.dto.patches.DebtorRequestPatchDTO;
import com.spring.springboot.dto.requests.DebtorRequestDTO;
import com.spring.springboot.dto.responses.DebtorResponseDTO;
import com.spring.springboot.dto.updates.DebtorRequestUpdateDTO;
import com.spring.springboot.models.Debtor;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DebtorMapper {

    Debtor toEntity(DebtorRequestDTO dto);

    Debtor toEntity(DebtorRequestUpdateDTO dto);

    DebtorResponseDTO toResponseDTO(Debtor entity);

    void updateDebtorFromPatchDTO(DebtorRequestPatchDTO patchDTO, @MappingTarget Debtor entity);
}
