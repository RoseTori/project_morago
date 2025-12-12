package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.NotificationRequestDTO;
import com.spring.springboot.dto.responses.NotificationResponseDTO;
import com.spring.springboot.dto.updates.NotificationRequestUpdateDTO;
import com.spring.springboot.models.Notification;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:02:00+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class NotificationMapperImpl implements NotificationMapper {

    @Override
    public Notification toEntity(NotificationRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Notification notification = new Notification();

        return notification;
    }

    @Override
    public Notification toEntity(NotificationRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Notification notification = new Notification();

        return notification;
    }

    @Override
    public NotificationResponseDTO toResponseDTO(Notification entity) {
        if ( entity == null ) {
            return null;
        }

        NotificationResponseDTO notificationResponseDTO = new NotificationResponseDTO();

        return notificationResponseDTO;
    }
}
