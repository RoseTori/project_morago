package com.spring.springboot.controllers;

import com.spring.springboot.dto.requests.RatingRequestDTO;
import com.spring.springboot.dto.responses.RatingResponseDTO;
import com.spring.springboot.dto.updates.RatingRequestUpdateDTO;
import com.spring.springboot.mappers.RatingMapper;
import com.spring.springboot.models.Rating;
import com.spring.springboot.services.interfaces.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {
    private final RatingService ratingService;
    private final RatingMapper ratingMapper;

    @PostMapping(path = "/")
    public ResponseEntity<RatingResponseDTO> create(
            @RequestBody RatingRequestDTO requestDTO) {

        Rating rating =  ratingMapper.toEntity(requestDTO);
        Rating savedRating = ratingService.save(rating, requestDTO.getRaterId(), requestDTO.getRatedId());

        RatingResponseDTO responseDTO = ratingMapper.toResponseDTO(savedRating);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping(path = "/")
    public ResponseEntity<Page<RatingResponseDTO>> listRatings(Pageable pageable) {
        Page<RatingResponseDTO> ratingDTO = ratingService.findAll(pageable);
        return new ResponseEntity<>(ratingDTO, HttpStatus.OK);
    }

    @GetMapping(path = "/rated/{ratedId}")
    public ResponseEntity<Page<RatingResponseDTO>> listRatingsForUser(@PathVariable("ratedId") Long ratedId, Pageable pageable) {
        Page<RatingResponseDTO> ratingDTO = ratingService.findAllByRatedUserId(ratedId, pageable);
        return new ResponseEntity<>(ratingDTO, HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<RatingResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Rating> foundRating = ratingService.findOne(id);

        return foundRating.map(rating -> {
            RatingResponseDTO responseDTO = ratingMapper.toResponseDTO(rating);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<RatingResponseDTO> update(@PathVariable("id") Long id, @RequestBody RatingRequestUpdateDTO ratingDTO) {
        if(!ratingService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        ratingDTO.setId(id);

        Rating incomingRating = ratingMapper.toEntity(ratingDTO);
        Rating savedRating = ratingService.save(incomingRating);

        return new ResponseEntity<>(ratingMapper.toResponseDTO(savedRating), HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if(!ratingService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        ratingService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
