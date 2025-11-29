package com.spring.springboot.controllers;

import com.spring.springboot.dto.TranslatorProfileRequestDTO;
import com.spring.springboot.dto.TranslatorProfileRequestUpdateDTO;
import com.spring.springboot.dto.TranslatorProfileResponseDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.User;
import com.spring.springboot.services.TranslatorProfileService;
import com.spring.springboot.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/profiles/translator")
public class TranslatorProfileController {

    private TranslatorProfileService translatorProfileService;
    private Mapper<TranslatorProfile, TranslatorProfileResponseDTO> mapperResponse;
    private Mapper<TranslatorProfile, TranslatorProfileRequestDTO> mapperRequest;
    private Mapper<TranslatorProfile, TranslatorProfileRequestUpdateDTO> mapperUpdate;
    private UserService userService;

    public TranslatorProfileController(Mapper<TranslatorProfile, TranslatorProfileRequestUpdateDTO> mapperUpdate,
                                       Mapper<TranslatorProfile, TranslatorProfileRequestDTO> mapperRequest,
                                       Mapper<TranslatorProfile, TranslatorProfileResponseDTO> mapperResponse,
                                       TranslatorProfileService translatorProfileService,
                                       UserService userService) {
        this.mapperUpdate = mapperUpdate;
        this.mapperRequest = mapperRequest;
        this.mapperResponse = mapperResponse;
        this.translatorProfileService = translatorProfileService;
        this.userService = userService;
    }

    @PostMapping(path = "/create/user/{Id}")
    public TranslatorProfileRequestDTO create(@RequestBody TranslatorProfileRequestDTO translatorProfile,
                                              @PathVariable Long userId) {
        User user = userService.findOne(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found"));

        TranslatorProfile profile = mapperRequest.mapToEntity(translatorProfile);

        if(profile.getCreatedAt() == null) {
            profile.setCreatedAt(LocalDateTime.now());
        }

        TranslatorProfile savedProfile = translatorProfileService.save(profile);
        user.setTranslatorProfile(savedProfile);
        userService.linkTranslatorProfile(userId, savedProfile);
        User linkedUser = userService.save(user);
        return mapperRequest.mapToDTO(linkedUser.getTranslatorProfile());
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<TranslatorProfileResponseDTO> read(@PathVariable("id") Long id) {
        Optional<TranslatorProfile> foundProfile = translatorProfileService.findOne(id);

        return foundProfile.map(TranslatorProfile -> {
            TranslatorProfileResponseDTO translatorProfileResponseDTO = mapperResponse.mapToDTO(TranslatorProfile);
            return new ResponseEntity<>(translatorProfileResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<TranslatorProfileResponseDTO>  update(@PathVariable("id") Long id, @RequestBody TranslatorProfileRequestUpdateDTO profileDTO) {
        if(!translatorProfileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        profileDTO.setId(id);

        TranslatorProfile incomingProfile =  mapperUpdate.mapToEntity(profileDTO);
        TranslatorProfile updatedProfile = translatorProfileService.save(incomingProfile);

        return new ResponseEntity<>(
                mapperResponse.mapToDTO(updatedProfile),
                HttpStatus.OK);
    }

    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity delete(@PathVariable("id") Long id) {
        if(!translatorProfileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        translatorProfileService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
