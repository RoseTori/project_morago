package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.requests.UserRequestDTO;
import com.spring.springboot.models.User;

import java.util.Optional;

public interface UserService {

    User createUser(UserRequestDTO dto);

    User save(User user);

    Optional<User> findById(Long id);
}