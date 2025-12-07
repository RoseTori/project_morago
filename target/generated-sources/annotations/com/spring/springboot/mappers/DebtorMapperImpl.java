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
    date = "2025-12-07T21:01:56+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class DebtorMapperImpl implements DebtorMapper {

    @Override
    public Debtor toEntity(DebtorRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Debtor.DebtorBuilder debtor = Debtor.builder();

        debtor.accountHolder( dto.getAccountHolder() );
        debtor.nameOfBank( dto.getNameOfBank() );
        debtor.isPaid( dto.getIsPaid() );

        return debtor.build();
    }

    @Override
    public Debtor toEntity(DebtorRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Debtor.DebtorBuilder debtor = Debtor.builder();

        debtor.id( dto.getId() );
        debtor.accountHolder( dto.getAccountHolder() );
        debtor.nameOfBank( dto.getNameOfBank() );
        debtor.isPaid( dto.getIsPaid() );

        return debtor.build();
    }

    @Override
    public DebtorResponseDTO toResponseDTO(Debtor entity) {
        if ( entity == null ) {
            return null;
        }

        DebtorResponseDTO.DebtorResponseDTOBuilder debtorResponseDTO = DebtorResponseDTO.builder();

        debtorResponseDTO.id( entity.getId() );
        debtorResponseDTO.accountHolder( entity.getAccountHolder() );
        debtorResponseDTO.nameOfBank( entity.getNameOfBank() );
        debtorResponseDTO.isPaid( entity.getIsPaid() );
        debtorResponseDTO.user( entity.getUser() );

        return debtorResponseDTO.build();
    }

    @Override
    public void updateDebtorFromPatchDTO(DebtorRequestPatchDTO patchDTO, Debtor entity) {
        if ( patchDTO == null ) {
            return;
        }

        entity.setIsPaid( patchDTO.getIsPaid() );
    }
}
