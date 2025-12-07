package com.spring.springboot.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "This is a public endpoint.";
    }

    @GetMapping("/secured")
    @PreAuthorize("isAuthenticated()")
    public String secured(Authentication authentication) {
        return "Hello " + authentication.getName() + ", you are authenticated!";
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')") // <--- extra layer
    @GetMapping("/admin")
    public String admin(Authentication authentication) {
        return "Hello admin " + authentication.getName() + "!";
    }
}