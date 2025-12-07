package com.spring.springboot.dto.requests;

import com.spring.springboot.models.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChangeUserRoleRequest {

    private Role role;   // CLIENT / INTERPRETER / ADMINISTRATOR
}