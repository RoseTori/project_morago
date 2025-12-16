package com.spring.springboot.dto.responses;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class WsNotificationDTO {
    private String type; // e.g. "TRANSLATOR_VERIFICATION"
    private String title; // e.g. "Verification approved"
    private String message; // human message
    private LocalDateTime timestamp;
}