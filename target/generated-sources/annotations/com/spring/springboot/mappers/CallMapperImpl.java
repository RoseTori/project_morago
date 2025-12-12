package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.CallRequestDTO;
import com.spring.springboot.dto.responses.CallResponseDTO;
import com.spring.springboot.dto.updates.CallStatusUpdateDTO;
import com.spring.springboot.models.Call;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:02:00+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class CallMapperImpl implements CallMapper {

    @Override
    public Call toEntity(CallRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Call call = new Call();

        return call;
    }

    @Override
    public Call toEntity(CallStatusUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Call call = new Call();

        return call;
    }

    @Override
    public CallResponseDTO toResponseDTO(Call call) {
        if ( call == null ) {
            return null;
        }

        CallResponseDTO callResponseDTO = new CallResponseDTO();

        return callResponseDTO;
    }
}
