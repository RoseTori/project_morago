package com.spring.springboot.mappers;

import com.spring.springboot.dto.requests.NotificationRequestDTO;
import com.spring.springboot.dto.responses.NotificationResponseDTO;
import com.spring.springboot.dto.updates.NotificationRequestUpdateDTO;
import com.spring.springboot.models.Notification;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-07T21:01:56+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class NotificationMapperImpl implements NotificationMapper {

    @Override
    public Notification toEntity(NotificationRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Notification.NotificationBuilder notification = Notification.builder();

        notification.title( dto.getTitle() );
        notification.text( dto.getText() );
        notification.date( dto.getDate() );
        notification.time( dto.getTime() );

        return notification.build();
    }

    @Override
    public Notification toEntity(NotificationRequestUpdateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Notification.NotificationBuilder notification = Notification.builder();

        notification.id( dto.getId() );
        notification.title( dto.getTitle() );
        notification.text( dto.getText() );
        notification.date( dto.getDate() );
        notification.time( dto.getTime() );

        return notification.build();
    }

    @Override
    public NotificationResponseDTO toResponseDTO(Notification entity) {
        if ( entity == null ) {
            return null;
        }

        NotificationResponseDTO.NotificationResponseDTOBuilder notificationResponseDTO = NotificationResponseDTO.builder();

        notificationResponseDTO.id( entity.getId() );
        notificationResponseDTO.title( entity.getTitle() );
        notificationResponseDTO.text( entity.getText() );
        notificationResponseDTO.date( entity.getDate() );
        notificationResponseDTO.time( entity.getTime() );
        notificationResponseDTO.user( entity.getUser() );

        return notificationResponseDTO.build();
    }
}
