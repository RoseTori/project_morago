package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.filters.UserFilterDTO;
import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.User;
import com.spring.springboot.models.UserProfile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserService {

    User createUser(UserRequestDTO dto);

    User save(User user);

    Optional<User> findById(Long id);

    Page<UserResponeDTO> findAllFilter(UserFilterDTO filters, Pageable pageable);

    Page<UserResponeDTO> findAll(Pageable pageable);

    Optional<User> findOne(Long id);

    boolean isExists(Long id);

    void delete(Long id);

    User linkTranslatorProfile(Long userId, TranslatorProfile profile);

    User linkUserProfile(Long userId, UserProfile profile);
}