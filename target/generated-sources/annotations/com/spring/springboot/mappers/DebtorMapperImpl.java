package com.spring.springboot.mappers;

import com.spring.springboot.dto.patches.DebtorRequestPatchDTO;
import com.spring.springboot.dto.requests.DebtorRequestDTO;
import com.spring.springboot.dto.responses.DebtorResponseDTO;
import com.spring.springboot.dto.updates.DebtorRequestUpdateDTO;
import com.spring.springboot.models.Debtor;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:02:00+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class DebtorMapperImpl implements DebtorMapper {

    @Override
    public Debtor toEntity(DebtorRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Debtor debtor = new Debtor();

        return debtor;
    }

    @Override
    public Debtor toEntity(DebtorRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Debtor debtor = new Debtor();

        return debtor;
    }

    @Override
    public DebtorResponseDTO toResponseDTO(Debtor entity) {
        if ( entity == null ) {
            return null;
        }

        DebtorResponseDTO debtorResponseDTO = new DebtorResponseDTO();

        return debtorResponseDTO;
    }

    @Override
    public void updateDebtorFromPatchDTO(DebtorRequestPatchDTO patchDTO, Debtor entity) {
        if ( patchDTO == null ) {
            return;
        }
    }
}
