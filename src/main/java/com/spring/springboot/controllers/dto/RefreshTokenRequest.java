package com.spring.springboot.controllers.dto;

import lombok.Data;

@Data
public class RefreshTokenRequest {
    private String refreshToken;
}