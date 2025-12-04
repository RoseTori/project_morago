package com.spring.springboot.controllers;

import com.spring.springboot.dto.patches.TranslatorProfilePatchDTO;
import com.spring.springboot.dto.patches.UserProfilePatchDTO;
import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.dto.updates.UserRequestUpdateDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.mappers.UserMapper;
import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.User;
import com.spring.springboot.models.UserProfile;
import com.spring.springboot.services.interfaces.TranslatorProfileService;
import com.spring.springboot.services.interfaces.UserProfileService;
import com.spring.springboot.services.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.NoSuchElementException;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;
    private UserMapper userMapper;
    private TranslatorProfileService translatorProfileService;
    private UserProfileService userProfileService;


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

    @PatchMapping(path = "/{userId}/translator-profile")
    public ResponseEntity<UserResponeDTO> linkTranslatorProfile(
            @PathVariable("userId") Long userId,
            @RequestBody TranslatorProfilePatchDTO request) { //

        Long profileId = request.getTranslatorProfileId();

        TranslatorProfile profile = translatorProfileService.findOne(profileId)
                .orElseThrow(() -> new NoSuchElementException("Translator Profile not found"));

        User updatedUser = userService.linkTranslatorProfile(userId, profile);

        return new ResponseEntity<>(
                userMapper.toResponseDTO(updatedUser),
                HttpStatus.OK);
    }

    @PatchMapping(path = "/{userId}/user-profile")
    public ResponseEntity<UserResponeDTO> linkUserProfile(
            @PathVariable("userId") Long userId,
            @RequestBody UserProfilePatchDTO request) {

        Long profileId = request.getUserProfileId();

        UserProfile profile = userProfileService.findOne(profileId)
                .orElseThrow(() -> new NoSuchElementException("User Profile not found"));

        User updatedUser = userService.linkUserProfile(userId, profile);

        return new ResponseEntity<>(
                userMapper.toResponseDTO(updatedUser),
                HttpStatus.OK);
    }
}
