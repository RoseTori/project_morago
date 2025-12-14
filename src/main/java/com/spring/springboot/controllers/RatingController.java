package com.spring.springboot.controllers;

import com.spring.springboot.dto.filters.RatingFilterDTO;
import com.spring.springboot.dto.requests.RatingRequestDTO;
import com.spring.springboot.dto.responses.RatingResponseDTO;
import com.spring.springboot.dto.updates.RatingRequestUpdateDTO;
import com.spring.springboot.mappers.RatingMapper;
import com.spring.springboot.models.Rating;
import com.spring.springboot.services.interfaces.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;
    private final RatingMapper ratingMapper;

    // Only authenticated users with roles that participate in calls (CLIENT/INTERPRETER) + ADMIN
    @PreAuthorize("hasAnyRole('CLIENT','INTERPRETER','ADMINISTRATOR')")
    @PostMapping(path = "/")
    public ResponseEntity<RatingResponseDTO> create(@RequestBody RatingRequestDTO requestDTO) {

        Rating rating = ratingMapper.toEntity(requestDTO);
        Rating savedRating = ratingService.save(rating, requestDTO.getRaterId(), requestDTO.getRatedId());

        RatingResponseDTO responseDTO = ratingMapper.toResponseDTO(savedRating);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    // Allow authenticated viewing; ownership restrictions (if needed) should be handled in service
    @PreAuthorize("isAuthenticated()")
    @GetMapping(path = "/")
    public ResponseEntity<Page<RatingResponseDTO>> listRatings(
            @RequestParam(required = false) Long raterId,
            @RequestParam(required = false) Long ratedId,
            @RequestParam(required = false) BigDecimal minGrade,
            @RequestParam(required = false) BigDecimal maxGrade,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDate,
            Pageable pageable) {

        RatingFilterDTO filters = RatingFilterDTO.builder()
                .raterId(raterId)
                .ratedId(ratedId)
                .minGrade(minGrade)
                .maxGrade(maxGrade)
                .fromDate(fromDate)
                .toDate(toDate)
                .build();

        Page<RatingResponseDTO> responseDTO = ratingService.findAll(filters, pageable);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping(path = "/rated/{ratedId}")
    public ResponseEntity<Page<RatingResponseDTO>> listRatingsForUser(
            @PathVariable("ratedId") Long ratedId,
            Pageable pageable) {

        Page<RatingResponseDTO> ratingDTO = ratingService.findAllByRatedUserId(ratedId, pageable);
        return new ResponseEntity<>(ratingDTO, HttpStatus.OK);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping(path = "/{id}")
    public ResponseEntity<RatingResponseDTO> read(@PathVariable("id") Long id) {
        Optional<Rating> foundRating = ratingService.findOne(id);

        return foundRating.map(rating -> {
            RatingResponseDTO responseDTO = ratingMapper.toResponseDTO(rating);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Update/delete ratings typically admin-only
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PutMapping(path = "/{id}")
    public ResponseEntity<RatingResponseDTO> update(
            @PathVariable("id") Long id,
            @RequestBody RatingRequestUpdateDTO ratingDTO) {

        if (!ratingService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        ratingDTO.setId(id);

        Rating incomingRating = ratingMapper.toEntity(ratingDTO);
        Rating savedRating = ratingService.save(incomingRating);

        return new ResponseEntity<>(ratingMapper.toResponseDTO(savedRating), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!ratingService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        ratingService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}