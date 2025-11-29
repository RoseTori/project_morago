package com.spring.springboot.controllers.dto;

import com.spring.springboot.models.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private Role role; // CLIENT / INTERPRETER / ADMINISTRATOR
}