package com.spring.springboot.services.implementations;

import com.spring.springboot.dto.filters.UserFilterDTO;
import com.spring.springboot.dto.responses.FileResponseDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.mappers.UserMapper;
import com.spring.springboot.models.File;
import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.User;
import com.spring.springboot.models.UserProfile;
import com.spring.springboot.repositories.Specifications.UserSpecification;
import com.spring.springboot.repositories.UserRepository;
import com.spring.springboot.services.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public User save(User user) {
        if (user.getCreatedAt() == null) {
            user.setCreatedAt(LocalDateTime.now());
        }
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserResponeDTO> findAllFilter(UserFilterDTO filters, Pageable pageable) {

        Specification<User> userSpec = UserSpecification.build(filters);
        Page<User> userPage = userRepository.findAll(userSpec, pageable);
        return userPage.map(userMapper::toResponseDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserResponeDTO> findAll(Pageable pageable) {
        Page<User> files = userRepository.findAll(pageable);

        return files.map(userMapper::toResponseDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findOne(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public boolean isExists(Long id) {
        return userRepository.existsById(id);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Transactional
    @Override
    public User linkTranslatorProfile(Long userId, TranslatorProfile profile) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found"));
        user.setTranslatorProfile(profile);
        return userRepository.save(user);
    }

    @Transactional
    @Override
    public User linkUserProfile(Long userId, UserProfile profile) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found"));
        user.setUserProfile(profile);
        return userRepository.save(user);
    }

}
