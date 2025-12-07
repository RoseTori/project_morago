package com.spring.springboot.dto.updates;

import com.spring.springboot.models.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotificationRequestUpdateDTO {

    private Long id;
    private String title;
    private String text;
    private LocalDate date;
    private LocalTime time;
    private Long userId;
}
