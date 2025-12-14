package com.spring.springboot.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final AuthenticationProvider authenticationProvider;
    private final CustomAccessDeniedHandler customAccessDeniedHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(ex -> ex.accessDeniedHandler(customAccessDeniedHandler))
                .authorizeHttpRequests(auth -> auth
                        // Public
                        .requestMatchers(
                                "/api/auth/**",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html"
                        ).permitAll()

                        // Admin-only resources
                        .requestMatchers("/api/admin/**").hasRole("ADMINISTRATOR")
                        .requestMatchers("/api/users/**").hasRole("ADMINISTRATOR")

                        // Business resources
                        .requestMatchers("/api/deposits/**").hasAnyRole("CLIENT", "ADMINISTRATOR")
                        .requestMatchers("/api/withdrawals/**").hasAnyRole("INTERPRETER", "ADMINISTRATOR")

                        // Notifications: allow authenticated (ownership enforced in controller/service)
                        .requestMatchers("/api/notifications/**").authenticated()

                        // Profiles: keep your existing intent
                        .requestMatchers("/api/profiles/user/**").hasAnyRole("CLIENT", "ADMINISTRATOR")
                        .requestMatchers("/api/profiles/translator/**").hasAnyRole("INTERPRETER", "ADMINISTRATOR")

                        // Test endpoints
                        .requestMatchers("/api/test/public").permitAll()
                        .requestMatchers("/api/test/secured").authenticated()
                        .requestMatchers("/api/test/admin").hasRole("ADMINISTRATOR")
                        .requestMatchers("/api/test/client").hasRole("CLIENT")
                        .requestMatchers("/api/test/interpreter").hasRole("INTERPRETER")

                        .anyRequest().authenticated()
                )
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}