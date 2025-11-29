package com.spring.springboot.services;

import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.UserProfile;

import java.util.List;
import java.util.Optional;

public interface UserProfileService {
    UserProfile save(UserProfile userProfile);

    List<UserProfile> findAll();

    Optional<UserProfile> findOne(Long id);

    boolean isExists(Long id);


    void delete(Long id);
}
