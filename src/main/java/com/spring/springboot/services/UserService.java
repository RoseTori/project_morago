package com.spring.springboot.services;

import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User save(User user);

    List<User> findAll();

    Optional<User> findOne(Long id);

    boolean isExists(Long id);

    void delete(Long id);

    User linkTranslatorProfile(Long userId, TranslatorProfile profile);
}
