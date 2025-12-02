package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.UserProfileRequestDTO;
import com.spring.springboot.dto.requests.UserProfileRequestUpdateDTO;
import com.spring.springboot.dto.responses.UserProfileResponseDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.User;
import com.spring.springboot.models.UserProfile;
import com.spring.springboot.repositories.UserProfileRepository;
import com.spring.springboot.services.UserProfileService;
import com.spring.springboot.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/api/profiles/user")
public class UserProfleController {
    private UserProfileRepository userProfileRepository;
    private Mapper<UserProfile, UserProfileResponseDTO> mapperResponse;
    private Mapper<UserProfile, UserProfileRequestDTO> mapperRequest;
    private Mapper<UserProfile, UserProfileRequestUpdateDTO> mapperUpdate;
    private UserService userService;
    private UserProfileService userProfileService;

    public UserProfleController(UserProfileRepository userProfileRepository,
                                Mapper<UserProfile, UserProfileResponseDTO> mapperResponse,
                                Mapper<UserProfile, UserProfileRequestDTO> mapperRequest,
                                Mapper<UserProfile, UserProfileRequestUpdateDTO> mapperUpdate,
                                UserService userService,
                                UserProfileService userProfileService) {
        this.userProfileRepository = userProfileRepository;
        this.mapperResponse = mapperResponse;
        this.mapperRequest = mapperRequest;
        this.mapperUpdate = mapperUpdate;
        this.userService = userService;
        this.userProfileService = userProfileService;
    }

    @PostMapping(path = "/user/{userId}")
    public ResponseEntity<UserProfileResponseDTO> create(@RequestBody UserProfileRequestDTO userProfile,
                                                         @PathVariable Long userId) {

        User user = userService.findOne(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found"));

        UserProfile profile = mapperRequest.mapToEntity(userProfile);

        UserProfile savedProfile = userProfileService.save(profile);

        user.setUserProfile(savedProfile);
        User linkedUser = userService.save(user);

        UserProfileResponseDTO responseDTO = mapperResponse.mapToDTO(linkedUser.getUserProfile());

        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<UserProfileResponseDTO> read(@PathVariable("id") Long id) {
        Optional<UserProfile> foundProfile = userProfileService.findOne(id);

        return foundProfile.map(UserProfile -> {
            UserProfileResponseDTO userProfileResponseDTO = mapperResponse.mapToDTO(UserProfile);
            return new ResponseEntity<>(userProfileResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<UserProfileResponseDTO>  update(@PathVariable("id") Long id, @RequestBody UserProfileRequestUpdateDTO profileDTO) {
        if(!userProfileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        profileDTO.setId(id);

        UserProfile incomingProfile =  mapperUpdate.mapToEntity(profileDTO);
        UserProfile updatedProfile = userProfileService.save(incomingProfile);

        return new ResponseEntity<>(
                mapperResponse.mapToDTO(updatedProfile),
                HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity delete(@PathVariable("id") Long id) {
        if(!userProfileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        userProfileService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
