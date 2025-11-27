package com.spring.springboot.controllers;

import com.spring.springboot.dto.UserRequestDTO;
import com.spring.springboot.dto.UserRequestUpdateDTO;
import com.spring.springboot.dto.UserResponeDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.User;
import com.spring.springboot.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;
    private Mapper<User, UserResponeDTO> mapperResponse;
    private Mapper<User, UserRequestDTO> mapperRequest;
    private Mapper<User, UserRequestUpdateDTO> mapperUpdate;


    public  UserController(UserService userService,
                           Mapper<User, UserResponeDTO> mapperResponse,
                           Mapper<User, UserRequestDTO> mapperRequest,
                           Mapper<User, UserRequestUpdateDTO> mapperUpdate) {
        this.userService = userService;
        this.mapperResponse = mapperResponse;
        this.mapperRequest = mapperRequest;
        this.mapperUpdate = mapperUpdate;
    }

    @PostMapping(path = "/create")
    public UserRequestDTO createUser(@RequestBody UserRequestDTO userDTO) {
        User user = mapperRequest.mapToEntity(userDTO);

        if (user.getCreatedAt() == null) {
            user.setCreatedAt(LocalDateTime.now());
        }
        User savedUser = userService.save(user);
        return mapperRequest.mapToDTO(savedUser);
    }

    @GetMapping(path = "/list")
    public List<UserResponeDTO> listUsers() {
        List<User> users =  userService.findAll();
        return users.stream()
                .map(mapperResponse::mapToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping(path = "/read/{id}")
    public ResponseEntity<UserResponeDTO> readUser(@PathVariable("id") Long id) {
        Optional<User> foundUser = userService.findOne(id);
        return foundUser.map(User -> {
           UserResponeDTO userResponeDTO = mapperResponse.mapToDTO(User);
           return new ResponseEntity<>(userResponeDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));

    }
    @PutMapping(path = "/update/{id}")
    public ResponseEntity<UserResponeDTO> fullUpdateUser(@PathVariable("id") Long id, @RequestBody UserRequestUpdateDTO userDTO) {

        if(!userService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        userDTO.setId(id);
        User user = mapperUpdate.mapToEntity(userDTO);
        User savedUser = userService.save(user);
        return new ResponseEntity<>(
                mapperResponse.mapToDTO(savedUser),
                HttpStatus.OK);
    }

    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity deleteUser(@PathVariable("id") Long id) {

        if(!userService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        userService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
