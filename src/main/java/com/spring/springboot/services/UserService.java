package com.spring.springboot.services;

import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.User;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User save(User user);

    Page<UserResponeDTO> findAll(Pageable pageable);

    Optional<User> findOne(Long id);

    boolean isExists(Long id);

    void delete(Long id);

    User linkTranslatorProfile(Long userId, TranslatorProfile profile);
}
