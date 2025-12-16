package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.mappers.UserMapper;
import com.spring.springboot.models.User;
import com.spring.springboot.services.interfaces.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping
    public ResponseEntity<UserResponeDTO> createUser(
            @Valid @RequestBody UserRequestDTO dto
    ) {
        User user = userService.createUser(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userMapper.toResponseDTO(user));
    }
}