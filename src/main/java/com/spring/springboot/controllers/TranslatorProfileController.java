package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.TranslatorProfileRequestDTO;
import com.spring.springboot.dto.requests.TranslatorProfileRequestUpdateDTO;
import com.spring.springboot.dto.responses.TranslatorProfileResponseDTO;
import com.spring.springboot.mappers.TranslatorProfileMapper;
import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.User;
import com.spring.springboot.services.interfaces.TranslatorProfileService;
import com.spring.springboot.services.interfaces.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/api/profiles/translator")
public class TranslatorProfileController {

    private final TranslatorProfileService translatorProfileService;
    private final TranslatorProfileMapper translatorProfileMapper;
    private final UserService userService;

    public TranslatorProfileController(TranslatorProfileService translatorProfileService,
                                       TranslatorProfileMapper translatorProfileMapper,
                                       UserService userService) {
        this.translatorProfileService = translatorProfileService;
        this.translatorProfileMapper = translatorProfileMapper;
        this.userService = userService;
    }

    @PostMapping(path = "/user/{userId}")
    public ResponseEntity<TranslatorProfileResponseDTO> create(@RequestBody TranslatorProfileRequestDTO translatorProfile,
                                                               @PathVariable Long userId) {

        User user = userService.findOne(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found"));

        TranslatorProfile profile = translatorProfileMapper.toEntity(translatorProfile);


        TranslatorProfile savedProfile = translatorProfileService.save(profile);

        user.setTranslatorProfile(savedProfile);
        User linkedUser = userService.save(user);

        TranslatorProfileResponseDTO responseDTO = translatorProfileMapper.toResponseDto(linkedUser.getTranslatorProfile());

        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<TranslatorProfileResponseDTO> read(@PathVariable("id") Long id) {
        Optional<TranslatorProfile> foundProfile = translatorProfileService.findOne(id);

        return foundProfile.map(profile -> {
            TranslatorProfileResponseDTO translatorProfileResponseDTO = translatorProfileMapper.toResponseDto(profile);
            return new ResponseEntity<>(translatorProfileResponseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<TranslatorProfileResponseDTO>  update(@PathVariable("id") Long id, @RequestBody TranslatorProfileRequestUpdateDTO profileDTO) {
        if(!translatorProfileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        profileDTO.setId(id);

        TranslatorProfile incomingProfile =  translatorProfileMapper.toEntity(profileDTO);
        TranslatorProfile updatedProfile = translatorProfileService.save(incomingProfile);

        return new ResponseEntity<>(
                translatorProfileMapper.toResponseDto(updatedProfile),
                HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity delete(@PathVariable("id") Long id) {
        if(!translatorProfileService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        translatorProfileService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
