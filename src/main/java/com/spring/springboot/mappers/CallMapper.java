package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.CallRequestDTO;
import com.spring.springboot.dto.responses.CallResponseDTO;
import com.spring.springboot.dto.updates.CallStatusUpdateDTO;
import com.spring.springboot.models.Call;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CallMapper {

    Call toEntity(CallRequestDTO dto);

    Call toEntity(CallStatusUpdateDTO dto);

    CallResponseDTO toResponseDTO(Call call);
}
