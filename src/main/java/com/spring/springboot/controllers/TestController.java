package com.spring.springboot.controllers;

import com.spring.springboot.models.User;
import com.spring.springboot.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TestController {

    private final UserRepository usersRepository;

    @PostMapping("/test-save")
    public User testSave(@RequestBody User user) {
        return usersRepository.save(user);
    }

    @GetMapping("/test-find-all")
    public List<User> findAll() {
        return usersRepository.findAll();
    }
}
