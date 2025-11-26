package com.spring.springboot.controllers;

import com.spring.springboot.dto.UserResponeDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.User;
import com.spring.springboot.services.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private UserService userService;
    private Mapper<User, UserResponeDTO> mapper;


    public  UserController(UserService userService, Mapper<User, UserResponeDTO> mapper) {
        this.userService = userService;
        this.mapper = mapper;
    }

    @PostMapping(path = "/users")
    public UserResponeDTO createUser(@RequestBody UserResponeDTO userDTO) {
        User user = mapper.mapToEntity(userDTO);
        User savedUser = userService.createUser(user);
        return mapper.mapToDTO(savedUser);
    }
}
