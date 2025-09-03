// src/main/java/com/example/cms/config/SecurityConfig.java
package com.example.cms.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Disable CSRF for APIs (if using JWT)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll() // Allow public endpoints
                        .requestMatchers("/api/courses/**").permitAll()
                        .requestMatchers("/api/register-course").authenticated()
                        .requestMatchers("/api/registrations/**").permitAll()
                        .requestMatchers("/api/my-courses/**").permitAll()
                        .requestMatchers("/api/my-lecturers/**").permitAll()
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**").permitAll() // ✅ Allow all OPTIONS requests
                        .anyRequest().authenticated()
                ).csrf(csrf -> csrf.disable())
                .headers(headers -> headers.frameOptions().disable());

        return http.build();
    }
}
