package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.dto.requests.UserRequestUpdateDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.mappers.UserMapper;
import com.spring.springboot.models.User;
import com.spring.springboot.services.interfaces.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;
    private UserMapper userMapper;


    public  UserController(UserService userService,
                           UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @PostMapping(path = "/")
    public ResponseEntity<UserResponeDTO> createUser(@RequestBody UserRequestDTO userDTO) {

        User user = userMapper.toEntity(userDTO);
        User savedUser = userService.save(user);

        UserResponeDTO responseDTO = userMapper.toResponseDTO(savedUser);

        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping(path = "/")
    public ResponseEntity<Page<UserResponeDTO>> listUsers(Pageable pageable) {

        Page<UserResponeDTO> usersPage = userService.findAll(pageable);

        return new ResponseEntity<>(usersPage, HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<UserResponeDTO> readUser(@PathVariable("id") Long id) {
        Optional<User> foundUser = userService.findOne(id);
        return foundUser.map(user -> {
            UserResponeDTO userResponeDTO = userMapper.toResponseDTO(user);
            return new ResponseEntity<>(userResponeDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));

    }
    @PutMapping(path = "/{id}")
    public ResponseEntity<UserResponeDTO> fullUpdateUser(@PathVariable("id") Long id, @RequestBody UserRequestUpdateDTO userDTO) {

        if(!userService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        userDTO.setId(id);

        User user = userMapper.toEntity(userDTO);
        User savedUser = userService.save(user);

        return new ResponseEntity<>(
                userMapper.toResponseDTO(savedUser),
                HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity deleteUser(@PathVariable("id") Long id) {

        if(!userService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        userService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
