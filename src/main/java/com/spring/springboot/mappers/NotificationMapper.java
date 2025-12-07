package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.NotificationRequestDTO;
import com.spring.springboot.dto.responses.NotificationResponseDTO;
import com.spring.springboot.dto.updates.NotificationRequestUpdateDTO;
import com.spring.springboot.models.Notification;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NotificationMapper {
    Notification toEntity(NotificationRequestDTO dto);

    Notification toEntity(NotificationRequestUpdateDTO dto);

    NotificationResponseDTO toResponseDTO(Notification entity);

}
