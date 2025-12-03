package com.spring.springboot.services.implementations;

import com.spring.springboot.models.UserProfile;
import com.spring.springboot.repositories.UserProfileRepository;
import com.spring.springboot.services.interfaces.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    UserProfileRepository userProfileRepository;

    public UserProfileServiceImpl(UserProfileRepository userProfileRepository) {
        this.userProfileRepository = userProfileRepository;
    }

    @Override
    public UserProfile save(UserProfile profile) {
        if (profile.getCreatedAt() == null) {
            profile.setCreatedAt(LocalDateTime.now());
        }
        return userProfileRepository.save(profile);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserProfile> findAll() {
        return StreamSupport.stream(userProfileRepository
                                .findAll()
                                .spliterator(),
                        false)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserProfile> findOne(Long id) {
        return userProfileRepository.findById(id);
    }

    @Override
    public boolean isExists(Long id) {
        return userProfileRepository.existsById(id);
    }

    @Override
    public void delete(Long id) {
        userProfileRepository.deleteById(id);
    }
}
